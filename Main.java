package LHM;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== LHM Medical Instrument Purchase & Lease System ===\n");

        LHMSystem system = new LHMSystem();

        
        MedicalInstrument scanner = new MedicalInstrument("INS-01", "Portable Ultrasound Scanner", 4500.00, 400.00, 15);
        MedicalInstrument monitor = new MedicalInstrument("INS-02", "ICU Patient Monitor", 1200.00, 120.00, 20);
        system.addInstrumentToCatalog(scanner);
        system.addInstrumentToCatalog(monitor);

        CorporateClient client = new CorporateClient("CL-101", "CityCare Clinics Ltd", "orders@citycare.co.uk", true);
        SalesOfficer officer = new SalesOfficer("ST-05", "Sarah Jenkins");

        
        System.out.println("--- Scenario A: Corporate Purchase Order ---");
        PurchaseOrder pOrder = system.createPurchaseOrder("ORD-501", client, officer, 2, "42 Harley Street, London");
        pOrder.addLineItem(scanner, 2);
        pOrder.addLineItem(monitor, 10); 
        Invoice inv1 = system.approveAndGenerateInvoice("ORD-501", "INV-9001");
        System.out.println(inv1.exportSummary());
        System.out.println("Remaining Scanner Stock: " + scanner.getStockLevel() + "\n");

        
        System.out.println("--- Scenario B: Corporate Lease Order ---");
        LeaseOrder lOrder = system.createLeaseOrder("ORD-502", client, officer, 12);
        lOrder.addLineItem(scanner, 3);
        System.out.println(lOrder.generateLeaseSchedule());
        Invoice inv2 = system.approveAndGenerateInvoice("ORD-502", "INV-9002");
        System.out.println(inv2.exportSummary() + "\n");

        
        System.out.println("--- Scenario C: OCL Constraint Validation ---");
        try {
            lOrder.addLineItem(scanner, 50); 
        } catch (IllegalStateException e) {
            System.out.println("Blocked as expected -> " + e.getMessage());
        }
    }
}
