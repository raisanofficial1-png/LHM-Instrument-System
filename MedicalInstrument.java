package LHM;

public class MedicalInstrument {
    private String instrumentId;
    private String name;
    private double purchasePrice;
    private double monthlyLeaseRate;
    private int stockLevel;

    public MedicalInstrument(String instrumentId, String name, double purchasePrice, double monthlyLeaseRate, int stockLevel) {
        // OCL Invariant: Prices must be positive and stock cannot be negative
        if (purchasePrice <= 0 || monthlyLeaseRate <= 0) {
            throw new IllegalArgumentException("OCL Invariant Violation: Prices must be greater than 0.");
        }
        if (stockLevel < 0) {
            throw new IllegalArgumentException("OCL Invariant Violation: Stock level cannot be negative.");
        }
        this.instrumentId = instrumentId;
        this.name = name;
        this.purchasePrice = purchasePrice;
        this.monthlyLeaseRate = monthlyLeaseRate;
        this.stockLevel = stockLevel;
    }

    public boolean checkAvailability(int qty) {
        return qty > 0 && stockLevel >= qty;
    }

    public void reduceStock(int qty) {
        // OCL Precondition: Must have enough stock before deducting
        if (!checkAvailability(qty)) {
            throw new IllegalStateException("OCL Precondition Violation: Insufficient stock for " + name);
        }
        this.stockLevel -= qty;
    }

    public String getInstrumentId() { return instrumentId; }
    public String getName() { return name; }
    public double getPurchasePrice() { return purchasePrice; }
    public double getMonthlyLeaseRate() { return monthlyLeaseRate; }
    public int getStockLevel() { return stockLevel; }
}
