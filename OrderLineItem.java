package LHM;

public class OrderLineItem {
    private MedicalInstrument instrument;
    private int quantity;

    public OrderLineItem(MedicalInstrument instrument, int quantity) {
        // OCL Multiplicity & Invariant: Must link to 1 instrument and quantity >= 1
        if (instrument == null) {
            throw new IllegalArgumentException("OCL Multiplicity Violation: Line item must reference a MedicalInstrument.");
        }
        if (quantity <= 0) {
            throw new IllegalArgumentException("OCL Invariant Violation: Order quantity must be at least 1.");
        }
        this.instrument = instrument;
        this.quantity = quantity;
    }

    public double getPurchaseSubtotal() {
        return instrument.getPurchasePrice() * quantity;
    }

    public double getMonthlyLeaseSubtotal() {
        return instrument.getMonthlyLeaseRate() * quantity;
    }

    public MedicalInstrument getInstrument() { return instrument; }
    public int getQuantity() { return quantity; }
}
