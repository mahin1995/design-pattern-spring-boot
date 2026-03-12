package com.example.ordersystem.creational.factory;

import com.example.ordersystem.domain.InvoiceFormat;
import java.util.Arrays;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import org.springframework.stereotype.Component;

@Component
public class InvoiceExporterFactory {

    private final Map<InvoiceFormat, InvoiceExporter> exporters;

    public InvoiceExporterFactory(java.util.List<InvoiceExporter> exporters) {
        this.exporters = exporters.stream()
                .collect(Collectors.toMap(InvoiceExporter::supports, Function.identity()));
    }

    public InvoiceExporter getExporter(InvoiceFormat format) {
        if (format == null) {
            throw new IllegalArgumentException("Invoice format must be provided");
        }

        InvoiceExporter exporter = exporters.get(format);
        if (exporter == null) {
            throw new IllegalArgumentException(
                    "Unsupported invoice format. Supported values: %s".formatted(Arrays.toString(InvoiceFormat.values()))
            );
        }
        return exporter;
    }
}

