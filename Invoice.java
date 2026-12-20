package LHM;

import java.time.LocalDate;

public class Invoice {
    private String invoiceId;
    private String orderId;
    private LocalDate issueDate;
    private double amountDue;

    public Invoice(String invoiceId, String orderId, double amountDue) {
        // OCL Postcondition: Invoice amount must be positive
        if (amountDue <= 0) {
            throw new IllegalArgumentException("OCL Postcondition Violation: Invoice amount must be positive.");
        }
        this.invoiceId = invoiceId;
        this.orderId = orderId;
        this.issueDate = LocalDate.now();
        this.amountDue = amountDue;
    }

    public String exportSummary() {
        return "Invoice [" + invoiceId + "] | Order: " + orderId + " | Date: " + issueDate + " | Total: GBP " + String.format("%.2f", amountDue);
    }

    public String getInvoiceId() { return invoiceId; }
    public double getAmountDue() { return amountDue; }
}
