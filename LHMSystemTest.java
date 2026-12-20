package LHM;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class LHMSystemTest {

    private LHMSystem system;
    private CorporateClient verifiedClient;
    private SalesOfficer officer;
    private MedicalInstrument scanner;
    private MedicalInstrument monitor;

    @Before
    public void setUp() {
        system = new LHMSystem();
        verifiedClient = new CorporateClient("CL-101", "CityCare Clinics Ltd", "orders@citycare.co.uk", true);
        officer = new SalesOfficer("ST-05", "Sarah Jenkins");
        scanner = new MedicalInstrument("INS-01", "Portable Ultrasound Scanner", 4500.00, 400.00, 15);
        monitor = new MedicalInstrument("INS-02", "ICU Patient Monitor", 1200.00, 120.00, 20);
        system.addInstrumentToCatalog(scanner);
        system.addInstrumentToCatalog(monitor);
    }

    @Test
    public void testPurchaseOrderWithBulkDiscount() {
        PurchaseOrder pOrder = system.createPurchaseOrder("ORD-501", verifiedClient, officer, 2, "42 Harley Street, London");
        pOrder.addLineItem(scanner, 2);
        pOrder.addLineItem(monitor, 10);
        Invoice inv = system.approveAndGenerateInvoice("ORD-501", "INV-9001");

        assertEquals(18900.00, inv.getAmountDue(), 0.01);
        assertEquals(13, scanner.getStockLevel());
        assertEquals("APPROVED", pOrder.getStatus());
    }

    @Test
    public void testLeaseOrderCalculation() {
        LeaseOrder lOrder = system.createLeaseOrder("ORD-502", verifiedClient, officer, 12);
        lOrder.addLineItem(scanner, 3);
        Invoice inv = system.approveAndGenerateInvoice("ORD-502", "INV-9002");

        assertEquals(14400.00, inv.getAmountDue(), 0.01);
        assertEquals(12, scanner.getStockLevel());
    }

    @Test(expected = IllegalStateException.class)
    public void testOCLStockShortageViolation() {
        PurchaseOrder pOrder = system.createPurchaseOrder("ORD-503", verifiedClient, officer, 1, "London");
        pOrder.addLineItem(scanner, 50);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testOCLUnverifiedClientViolation() {
        CorporateClient unverified = new CorporateClient("CL-999", "Unverified Co", "test@co.uk", false);
        system.createPurchaseOrder("ORD-504", unverified, officer, 1, "London");
    }

    @Test(expected = IllegalArgumentException.class)
    public void testOCLInvalidLeaseDurationViolation() {
        system.createLeaseOrder("ORD-505", verifiedClient, officer, 0);
    }
}