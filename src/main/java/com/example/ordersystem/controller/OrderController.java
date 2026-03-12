package com.example.ordersystem.controller;

import com.example.ordersystem.domain.FulfillmentType;
import com.example.ordersystem.domain.InvoiceFormat;
import com.example.ordersystem.domain.ShippingProviderType;
import com.example.ordersystem.dto.CheckoutRequest;
import com.example.ordersystem.dto.CheckoutResponse;
import com.example.ordersystem.dto.FulfillmentResponse;
import com.example.ordersystem.dto.InvoiceResponse;
import com.example.ordersystem.dto.OrderSummaryResponse;
import com.example.ordersystem.dto.ShippingQuoteResponse;
import com.example.ordersystem.service.CheckoutService;
import com.example.ordersystem.service.FulfillmentService;
import com.example.ordersystem.service.InvoiceService;
import com.example.ordersystem.service.OrderSummaryService;
import com.example.ordersystem.service.ShippingQuoteService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final CheckoutService checkoutService;
    private final InvoiceService invoiceService;
    private final FulfillmentService fulfillmentService;
    private final OrderSummaryService orderSummaryService;
    private final ShippingQuoteService shippingQuoteService;

    public OrderController(
            CheckoutService checkoutService,
            InvoiceService invoiceService,
            FulfillmentService fulfillmentService,
            OrderSummaryService orderSummaryService,
            ShippingQuoteService shippingQuoteService
    ) {
        this.checkoutService = checkoutService;
        this.invoiceService = invoiceService;
        this.fulfillmentService = fulfillmentService;
        this.orderSummaryService = orderSummaryService;
        this.shippingQuoteService = shippingQuoteService;
    }

    @PostMapping("/checkout")
    public ResponseEntity<CheckoutResponse> checkout(@Valid @RequestBody CheckoutRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(checkoutService.checkout(request));
    }

    @GetMapping("/{orderId}/invoice")
    public InvoiceResponse generateInvoice(@PathVariable Long orderId, @RequestParam InvoiceFormat format) {
        return invoiceService.generateInvoice(orderId, format);
    }

    @GetMapping("/{orderId}/summary")
    public OrderSummaryResponse getSummary(@PathVariable Long orderId) {
        return orderSummaryService.getSummary(orderId);
    }

    @GetMapping("/{orderId}/shipping-quote")
    public ShippingQuoteResponse getShippingQuote(@PathVariable Long orderId, @RequestParam ShippingProviderType provider) {
        return shippingQuoteService.getQuote(orderId, provider);
    }

    @PostMapping("/{orderId}/fulfill")
    public FulfillmentResponse fulfill(@PathVariable Long orderId, @RequestParam FulfillmentType type) {
        return fulfillmentService.fulfill(orderId, type);
    }
}

