package com.example.ordersystem;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.example.ordersystem.domain.PaymentMethod;
import com.fasterxml.jackson.databind.JsonNode;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

@SpringBootTest
@AutoConfigureMockMvc
class EndToEndFlowTest extends IntegrationTestSupport {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void checkoutInvoiceObserverAndFulfillmentFlowWorksTogether() throws Exception {
        MvcResult checkoutResult = mockMvc.perform(post("/api/orders/checkout")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(checkoutRequest(PaymentMethod.WALLET))))
                .andExpect(status().isCreated())
                .andReturn();

        JsonNode checkoutJson = objectMapper.readTree(checkoutResult.getResponse().getContentAsString());
        long orderId = checkoutJson.get("orderId").asLong();

        MvcResult eventResult = mockMvc.perform(get("/api/events/order/{orderId}", orderId))
                .andExpect(status().isOk())
                .andReturn();
        JsonNode eventJson = objectMapper.readTree(eventResult.getResponse().getContentAsString());

        MvcResult invoiceResult = mockMvc.perform(get("/api/orders/{orderId}/invoice", orderId)
                        .param("format", "JSON"))
                .andExpect(status().isOk())
                .andReturn();
        JsonNode invoiceJson = objectMapper.readTree(invoiceResult.getResponse().getContentAsString());

        MvcResult summaryResult = mockMvc.perform(get("/api/orders/{orderId}/summary", orderId))
                .andExpect(status().isOk())
                .andReturn();
        JsonNode summaryJson = objectMapper.readTree(summaryResult.getResponse().getContentAsString());

        MvcResult shippingResult = mockMvc.perform(get("/api/orders/{orderId}/shipping-quote", orderId)
                        .param("provider", "LEGACY_EXPRESS"))
                .andExpect(status().isOk())
                .andReturn();
        JsonNode shippingJson = objectMapper.readTree(shippingResult.getResponse().getContentAsString());

        MvcResult fulfillResult = mockMvc.perform(post("/api/orders/{orderId}/fulfill", orderId)
                        .param("type", "DIGITAL"))
                .andExpect(status().isOk())
                .andReturn();
        JsonNode fulfillJson = objectMapper.readTree(fulfillResult.getResponse().getContentAsString());

        assertThat(checkoutJson.get("strategyUsed").asText()).isEqualTo("WalletPaymentStrategy");
        assertThat(eventJson.get("events")).hasSize(3);
        assertThat(invoiceJson.get("exporterUsed").asText()).isEqualTo("JsonInvoiceExporter");
        assertThat(invoiceJson.get("content").asText()).contains("\"orderId\":%d".formatted(orderId));
        assertThat(summaryJson.get("builderUsed").asText()).isEqualTo("OrderSummaryResponseBuilder");
        assertThat(summaryJson.get("highlights")).hasSize(3);
        assertThat(shippingJson.get("integrationStyle").asText()).isEqualTo("Adapter via LegacyExpressShippingAdapter");
        assertThat(fulfillJson.get("templateUsed").asText()).isEqualTo("DigitalOrderFulfillmentService");
        assertThat(fulfillJson.get("status").asText()).isEqualTo("FULFILLED");
    }
}

