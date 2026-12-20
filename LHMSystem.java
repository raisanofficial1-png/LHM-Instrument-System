
package LHM;

import java.util.HashMap;
import java.util.Map;

public class LHMSystem {
    private Map<String, MedicalInstrument> catalog = new HashMap<>();
    private Map<String, InstrumentOrder> orders = new HashMap<>();

    public void addInstrumentToCatalog(MedicalInstrument instrument) {
        catalog.put(instrument.getInstrumentId(), instrument);
    }

    public MedicalInstrument getInstrument(String instrumentId) {
        return catalog.get(instrumentId);
    }

    public PurchaseOrder createPurchaseOrder(String orderId, CorporateClient client, SalesOfficer officer, int warrantyYears, String address) {
        PurchaseOrder order = new PurchaseOrder(orderId, client, officer, warrantyYears, address);
        orders.put(orderId, order);
        return order;
    }

    public LeaseOrder createLeaseOrder(String orderId, CorporateClient client, SalesOfficer officer, int durationMonths) {
        LeaseOrder order = new LeaseOrder(orderId, client, officer, durationMonths);
        orders.put(orderId, order);
        return order;
    }

    public Invoice approveAndGenerateInvoice(String orderId, String invoiceId) {
        InstrumentOrder order = orders.get(orderId);
        if (order == null) {
            throw new IllegalArgumentException("Order ID not found: " + orderId);
        }
        double total = order.calculateTotal();
        order.setStatus("APPROVED");
        Invoice invoice = new Invoice(invoiceId, orderId, total);
        sendNotification(order.getClient().getContactEmail(), "Order " + orderId + " confirmed. " + invoice.exportSummary());
        return invoice;
    }

    public void sendNotification(String email, String message) {
        System.out.println("[EMAIL TO " + email + "]: " + message);
    }
}