package SmartInsurance;

import java.lang.Math;

public class CarInsurance extends InsurancePolicy implements RiskEvaluable{
    private int carAge;
    private boolean hasAccidentHistory;
    
    public CarInsurance(String policyId, String ownerName, double premium, double coverageAmount, int carAge, boolean hasAccidentHistory) throws InvalidPolicyDataException{
        super(policyId, ownerName, premium, coverageAmount);

        PolicyValidator.validateNonEmpty(ownerName);
        PolicyValidator.validatePositive(premium, "premium");
        PolicyValidator.validatePositive(coverageAmount, "coverage");
        PolicyValidator.validateAge(carAge, "car age");

        this.carAge = carAge;
        this.hasAccidentHistory = hasAccidentHistory;
    }

    public int getCarAge() {
        return carAge;
    }

    public boolean getHasAccidentHistory() {
        return hasAccidentHistory;
    }
    @Override
    public String getType() {
        return "CarInsurance";
    }

    @Override
    public double calculateClaimAmount(double damageCost) throws InvalidPolicyDataException{
        if (hasAccidentHistory == true) {
            return 0.70 * Math.min(damageCost, getCoverageAmount());
        }
        else {
            return 0.90 * Math.min(damageCost, getCoverageAmount());
        }
    }

    @Override
    public int getRiskLevel() {
        int risk = 1;
        if (carAge > 10) {
            risk = 4;
        }
        if (hasAccidentHistory == true) {
            risk += 2;
        }
        return risk;
    }
}
