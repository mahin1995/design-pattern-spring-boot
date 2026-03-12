package com.example.ordersystem;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.example.ordersystem.domain.PaymentMethod;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

@SpringBootTest
@AutoConfigureMockMvc
class OrderControllerTest extends IntegrationTestSupport {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void checkoutEndpointReturnsCreatedResponse() throws Exception {
        mockMvc.perform(post("/api/orders/checkout")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(checkoutRequest(PaymentMethod.CARD))))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.strategyUsed").value("CardPaymentStrategy"))
                .andExpect(jsonPath("$.chargedAmount").value(102.00));
    }

    @Test
    void checkoutEndpointRejectsInvalidPaymentMethod() throws Exception {
        mockMvc.perform(post("/api/orders/checkout")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "customerName": "Alice",
                                  "items": [{"productName": "Book", "quantity": 1, "unitPrice": 10.00}],
                                  "paymentMethod": "CRYPTO"
                                }
                                """))
                .andExpect(status().isBadRequest());
    }

    @Test
    void invoiceEndpointReturnsSelectedExporter() throws Exception {
        Long orderId = createOrder(PaymentMethod.CARD);

        mockMvc.perform(get("/api/orders/{orderId}/invoice", orderId)
                        .param("format", "PDF"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.exporterUsed").value("PdfInvoiceExporter"))
                .andExpect(jsonPath("$.format").value("PDF"));
    }

    @Test
    void invoiceEndpointRejectsInvalidFormat() throws Exception {
        Long orderId = createOrder(PaymentMethod.CARD);

        mockMvc.perform(get("/api/orders/{orderId}/invoice", orderId)
                        .param("format", "XML"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void summaryEndpointReturnsBuilderOutput() throws Exception {
        Long orderId = createOrder(PaymentMethod.WALLET);

        mockMvc.perform(get("/api/orders/{orderId}/summary", orderId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.builderUsed").value("OrderSummaryResponseBuilder"))
                .andExpect(jsonPath("$.highlights.length()").value(3));
    }

    @Test
    void shippingQuoteEndpointReturnsAdaptedLegacyQuote() throws Exception {
        Long orderId = createOrder(PaymentMethod.CARD);

        mockMvc.perform(get("/api/orders/{orderId}/shipping-quote", orderId)
                        .param("provider", "LEGACY_EXPRESS"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.providerName").value("LegacyExpress"))
                .andExpect(jsonPath("$.integrationStyle").value("Adapter via LegacyExpressShippingAdapter"));
    }

    @Test
    void shippingQuoteEndpointRejectsInvalidProvider() throws Exception {
        Long orderId = createOrder(PaymentMethod.CARD);

        mockMvc.perform(get("/api/orders/{orderId}/shipping-quote", orderId)
                        .param("provider", "SLOW_BOAT"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void fulfillmentEndpointReturnsTemplateDrivenSteps() throws Exception {
        Long orderId = createOrder(PaymentMethod.WALLET);

        mockMvc.perform(post("/api/orders/{orderId}/fulfill", orderId)
                        .param("type", "DIGITAL"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.templateUsed").value("DigitalOrderFulfillmentService"))
                .andExpect(jsonPath("$.steps[1]").value("Allocated digital license for order %d".formatted(orderId)));
    }

    @Test
    void fulfillmentEndpointRejectsInvalidType() throws Exception {
        Long orderId = createOrder(PaymentMethod.CARD);

        mockMvc.perform(post("/api/orders/{orderId}/fulfill", orderId)
                        .param("type", "SAME_DAY"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void eventHistoryEndpointShowsObserverResults() throws Exception {
        Long orderId = createOrder(PaymentMethod.CARD);

        mockMvc.perform(get("/api/events/order/{orderId}", orderId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.orderId").value(orderId))
                .andExpect(jsonPath("$.events.length()").value(3));
    }

    @Test
    void checkoutEndpointShowsChainValidationFailureForLargeCodOrder() throws Exception {
        mockMvc.perform(post("/api/orders/checkout")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "customerName": "Alice",
                                  "items": [{"productName": "Laptop", "quantity": 3, "unitPrice": 100.00}],
                                  "paymentMethod": "CASH_ON_DELIVERY"
                                }
                                """))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value("Chain validation failed: cash on delivery is limited to orders up to 250.00"));
    }

    private Long createOrder(PaymentMethod paymentMethod) throws Exception {
        MvcResult result = mockMvc.perform(post("/api/orders/checkout")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(checkoutRequest(paymentMethod))))
                .andExpect(status().isCreated())
                .andReturn();

        return objectMapper.readTree(result.getResponse().getContentAsString()).get("orderId").asLong();
    }
}

