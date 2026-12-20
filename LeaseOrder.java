
package LHM;

public class LeaseOrder extends InstrumentOrder {
    private int durationMonths;

    public LeaseOrder(String orderId, CorporateClient client, SalesOfficer officer, int durationMonths) {
        super(orderId, client, officer);
        
        if (durationMonths <= 0) {
            throw new IllegalArgumentException("OCL Invariant Violation: Lease duration must be greater than 0 months.");
        }
        this.durationMonths = durationMonths;
    }

    @Override
    public double calculateTotal() {
        if (lineItems.isEmpty()) {
            throw new IllegalStateException("OCL Multiplicity Violation: Order must have at least one line item.");
        }
        double monthlyTotal = 0.0;
        for (OrderLineItem item : lineItems) {
            monthlyTotal += item.getMonthlyLeaseSubtotal();
        }
        double grandTotal = monthlyTotal * durationMonths;
        
        if (getTotalQuantity() > 10) {
            grandTotal = grandTotal * 0.90;
        }
        return grandTotal;
    }

    public String generateLeaseSchedule() {
        double monthlyInstallment = calculateTotal() / durationMonths;
        return "Lease Plan: " + durationMonths + " months @ GBP " + String.format("%.2f", monthlyInstallment) + "/month";
    }

    public int getDurationMonths() { return durationMonths; }
}
