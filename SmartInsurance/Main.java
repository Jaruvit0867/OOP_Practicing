package SmartInsurance;

import java.util.*;

public class Main {
    public static void main(String[] args) throws InvalidPolicyDataException {
        CarInsurance c1 = null;
        CarInsurance c2 = null;
        HealthInsurance h1 = null;
        HealthInsurance h2 = null;

        try {
         c1 = new CarInsurance("C002", "Noot", 100, 50000, 3, false);
         c2 = new CarInsurance("C011", "Nut", 120, 60000, 11, true);
         h1 = new HealthInsurance("H091", "Caoco", 70, 20000, 20, false);
         h2 = new HealthInsurance("H024", "Bai", 140, 20000, 61, true);
        } catch (InvalidPolicyDataException e) {
            System.out.println("error " + e.getMessage());
        } finally {
            System.out.println("Operation Success");
        }

        InsuranceManager m1 = new InsuranceManager();
        m1.addPolicy(c1);
        m1.addPolicy(c2);
        m1.addPolicy(h1);
        m1.addPolicy(h2);

        m1.printRiskyPolicies(5);

        Map<String, Double> g1 = m1.groupCoverageByType();
        System.out.println(g1);

        m1.processClaim("C002", 40000);

        
    }
    
}
