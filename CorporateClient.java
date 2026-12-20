package LHM;

public class CorporateClient {
    private String clientId;
    private String companyName;
    private String contactEmail;
    private boolean isVerified;

    public CorporateClient(String clientId, String companyName, String contactEmail, boolean isVerified) {
        if (clientId == null || clientId.isEmpty()) {
            throw new IllegalArgumentException("OCL Violation: Client ID cannot be empty.");
        }
        this.clientId = clientId;
        this.companyName = companyName;
        this.contactEmail = contactEmail;
        this.isVerified = isVerified;
    }

    public String getClientId() { return clientId; }
    public String getCompanyName() { return companyName; }
    public String getContactEmail() { return contactEmail; }
    public boolean isVerified() { return isVerified; }
}

