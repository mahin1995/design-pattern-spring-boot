package com.example.ordersystem;

import static org.assertj.core.api.Assertions.assertThat;

import com.example.ordersystem.domain.PaymentMethod;
import com.example.ordersystem.dto.CheckoutResponse;
import com.example.ordersystem.service.CheckoutService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class CheckoutServiceTest extends IntegrationTestSupport {

    @Autowired
    private CheckoutService checkoutService;

    @Test
    void checkoutUsesCardStrategyForCardPayments() {
        CheckoutResponse response = checkoutService.checkout(checkoutRequest(PaymentMethod.CARD));

        assertThat(response.strategyUsed()).isEqualTo("CardPaymentStrategy");
        assertThat(response.totalAmount()).isEqualByComparingTo("100.00");
        assertThat(response.chargedAmount()).isEqualByComparingTo("102.00");
    }

    @Test
    void checkoutUsesCashOnDeliveryStrategyForCashOnDeliveryPayments() {
        CheckoutResponse response = checkoutService.checkout(checkoutRequest(PaymentMethod.CASH_ON_DELIVERY));

        assertThat(response.strategyUsed()).isEqualTo("CashOnDeliveryPaymentStrategy");
        assertThat(response.chargedAmount()).isEqualByComparingTo("115.00");
    }

    @Test
    void checkoutUsesWalletStrategyForWalletPayments() {
        CheckoutResponse response = checkoutService.checkout(checkoutRequest(PaymentMethod.WALLET));

        assertThat(response.strategyUsed()).isEqualTo("WalletPaymentStrategy");
        assertThat(response.chargedAmount()).isEqualByComparingTo("95.00");
    }
}

