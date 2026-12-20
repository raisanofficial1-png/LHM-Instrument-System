package LHM;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public abstract class InstrumentOrder {
    protected String orderId;
    protected LocalDate orderDate;
    protected String status;
    protected CorporateClient client;
    protected SalesOfficer officer;
    protected List<OrderLineItem> lineItems;

    public InstrumentOrder(String orderId, CorporateClient client, SalesOfficer officer) {
        
        if (client == null || !client.isVerified()) {
            throw new IllegalArgumentException("OCL Precondition Violation: Client must be verified.");
        }
        this.orderId = orderId;
        this.orderDate = LocalDate.now();
        this.status = "PENDING";
        this.client = client;
        this.officer = officer;
        this.lineItems = new ArrayList<>();
    }

    public void addLineItem(MedicalInstrument instrument, int qty) {
        if (!instrument.checkAvailability(qty)) {
            throw new IllegalStateException("Stock shortage for instrument: " + instrument.getName());
        }
        instrument.reduceStock(qty);
        lineItems.add(new OrderLineItem(instrument, qty));
    }

    public int getTotalQuantity() {
        int total = 0;
        for (OrderLineItem item : lineItems) {
            total += item.getQuantity();
        }
        return total;
    }

   
    public abstract double calculateTotal();

    public String getOrderId() { return orderId; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public CorporateClient getClient() { return client; }
    public List<OrderLineItem> getLineItems() { return lineItems; }
}
