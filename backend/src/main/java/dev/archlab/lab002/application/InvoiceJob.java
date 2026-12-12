package dev.archlab.lab002.application;

import org.springframework.stereotype.Component;

// Developer B
@Component
public class InvoiceJob extends Job {

    private final InvoiceService invoiceService;

    public InvoiceJob(InvoiceService invoiceService) {
        this.invoiceService = invoiceService;
    }

    @Override
    protected void doWork(Long jobId) {
        invoiceService.generateInvoice();
    }
}
