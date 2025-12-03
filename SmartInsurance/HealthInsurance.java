package SmartInsurance;

public class HealthInsurance extends InsurancePolicy implements RiskEvaluable{
    private int age;
    private boolean hasChronicDisease;

    public HealthInsurance(String policyId, String ownerName, double premium, double coverageAmount, int age, boolean hasChronicDisease) throws InvalidPolicyDataException{
        super(policyId, ownerName, premium, coverageAmount);
        
        PolicyValidator.validateNonEmpty(ownerName);
        PolicyValidator.validatePositive(premium, "premium");
        PolicyValidator.validatePositive(coverageAmount, "coverage");
        PolicyValidator.validateAge(age, "age");

        this.age = age;
        this.hasChronicDisease = hasChronicDisease;
    }

    public int getAge() {
        return age;
    }

    public boolean getHasChronicDisease() {
        return hasChronicDisease;
    }

    @Override
    public String getType() {
        return "HealthInsurance";
    }

    @Override
    public double calculateClaimAmount(double damageCost) throws InvalidPolicyDataException{
        if(hasChronicDisease == true) {
            return 0.80 * Math.min(damageCost, getCoverageAmount());
        }
        else {
            return 0.95 * Math.min(damageCost, getCoverageAmount());
        }
    }

    @Override
    public int getRiskLevel() {
        int risk = 1;
        if (getAge() > 50) {
            risk = 6;
        }
        if (hasChronicDisease == true) {
            risk += 3;
        }
        return risk;
    }
}
