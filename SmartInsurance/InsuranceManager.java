package SmartInsurance;

import java.util.*;

public class InsuranceManager {
    private List<InsurancePolicy> policies;

    public InsuranceManager() {
        policies = new ArrayList<>();
    }

    public void addPolicy(InsurancePolicy p) {
        policies.add(p);
    }

    public InsurancePolicy findById(String id) {
        for(InsurancePolicy i : policies) {
            if (i.getPolicyId().equals(id)) {
                return i;
            }
        }
        return null;
    }

    public Map<String, Double> groupCoverageByType() {
        Map<String, Double> gtype = new HashMap<>();
        for (InsurancePolicy i : policies) {
            if (gtype.containsKey(i.getType())) {
                gtype.put(i.getType(), gtype.get(i.getType()) + i.getCoverageAmount());
            }
            else {
                gtype.put(i.getType(), i.getCoverageAmount());
            }
        }
        return gtype;
    }

    public InsurancePolicy getHighestCoveragePolicy() {
        InsurancePolicy highest = policies.get(0);
        for (InsurancePolicy i : policies) {
            if (i.getCoverageAmount() > highest.getCoverageAmount()) {
                highest = i;
            }
        }
        return highest;
    }

    public void printRiskyPolicies(int threshold) {
        for (InsurancePolicy i : policies) {
            if (i instanceof RiskEvaluable) {
                if ( ((RiskEvaluable)i).getRiskLevel() >= threshold ) {
                    System.out.println(i.getInfo());
                }
            }
        }
    }

    public void processClaim(String id, double damage) {
        try {
            for(InsurancePolicy i : policies) {
                if (i.getPolicyId().equals(id)) {
                    double paid = i.calculateClaimAmount(damage);
                    System.out.println("Claim paid: " + paid);
                    return;
                }
            }
        } catch (InvalidPolicyDataException e) {
            System.out.println("Cannot Process Claim: " + e.getMessage());
        } finally {
            System.out.println("Operation Success");
        }
        System.out.println("Policy not found: " + id);
    }
}
