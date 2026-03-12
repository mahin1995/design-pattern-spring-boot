package com.example.ordersystem;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import com.example.ordersystem.domain.InvoiceFormat;
import com.example.ordersystem.creational.factory.CsvInvoiceExporter;
import com.example.ordersystem.creational.factory.InvoiceExporterFactory;
import com.example.ordersystem.creational.factory.JsonInvoiceExporter;
import com.example.ordersystem.creational.factory.PdfInvoiceExporter;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class InvoiceExporterFactoryTest extends IntegrationTestSupport {

    @Autowired
    private InvoiceExporterFactory invoiceExporterFactory;

    @Test
    void factoryReturnsPdfExporter() {
        assertThat(invoiceExporterFactory.getExporter(InvoiceFormat.PDF)).isInstanceOf(PdfInvoiceExporter.class);
    }

    @Test
    void factoryReturnsCsvExporter() {
        assertThat(invoiceExporterFactory.getExporter(InvoiceFormat.CSV)).isInstanceOf(CsvInvoiceExporter.class);
    }

    @Test
    void factoryReturnsJsonExporter() {
        assertThat(invoiceExporterFactory.getExporter(InvoiceFormat.JSON)).isInstanceOf(JsonInvoiceExporter.class);
    }

    @Test
    void factoryRejectsMissingFormat() {
        assertThatThrownBy(() -> invoiceExporterFactory.getExporter(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Invoice format must be provided");
    }
}

