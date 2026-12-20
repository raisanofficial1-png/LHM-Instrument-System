package LHM;

public class PurchaseOrder extends InstrumentOrder {
    private int warrantyYears;
    private String shippingAddress;

    public PurchaseOrder(String orderId, CorporateClient client, SalesOfficer officer, int warrantyYears, String shippingAddress) {
        super(orderId, client, officer);
        this.warrantyYears = warrantyYears;
        this.shippingAddress = shippingAddress;
    }

    @Override
    public double calculateTotal() {
        
        if (lineItems.isEmpty()) {
            throw new IllegalStateException("OCL Multiplicity Violation: Order must have at least one line item.");
        }
        double subtotal = 0.0;
        for (OrderLineItem item : lineItems) {
            subtotal += item.getPurchaseSubtotal();
        }
        
        if (getTotalQuantity() > 10) {
            subtotal = subtotal * 0.90;
        }
        return subtotal;
    }

    public int getWarrantyYears() { return warrantyYears; }
    public String getShippingAddress() { return shippingAddress; }
}
