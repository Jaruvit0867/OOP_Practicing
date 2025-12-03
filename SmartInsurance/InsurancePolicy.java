package SmartInsurance;

public abstract class InsurancePolicy {
    private String policyId;
    private String ownerName;
    private double premium;
    private double coverageAmount;

    public InsurancePolicy(String policyId, String ownerName, double premium, double coverageAmount) {
        this.policyId = policyId;
        this.ownerName = ownerName;
        this.premium = premium;
        this.coverageAmount = coverageAmount;
    }

    public String getPolicyId() {
        return policyId;
    }
    
    public String getOwnerName() {
        return ownerName;
    }

    public double getPremium() {
        return premium;
    }

    public double getCoverageAmount() {
        return coverageAmount;
    }

    abstract String getType();

    abstract double calculateClaimAmount(double damageCost) throws InvalidPolicyDataException;

    public String getInfo() {
        return String.format("[%s] %s - Premium: %.2f Coverage: %.2f", getType(), policyId, premium, coverageAmount);
    }
}

