package LHM;

public class SalesOfficer {
    private String staffId;
    private String fullName;

    public SalesOfficer(String staffId, String fullName) {
        this.staffId = staffId;
        this.fullName = fullName;
    }

    public String getStaffId() { return staffId; }
    public String getFullName() { return fullName; }
}
