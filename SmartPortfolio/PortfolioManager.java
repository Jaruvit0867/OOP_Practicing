package SmartPortfolio;

import java.util.*;

public class PortfolioManager {
    private List<Asset> assets;

    public PortfolioManager() {
        assets = new ArrayList<>();
    }

    public void addAsset(Asset a) {
        assets.add(a);
    }
    
    public double getTotalPortfolioValue() {
        double total = 0;
        for (Asset a : assets) {
            total += a.calculateCurrentValue();
        }
        return total;
    }

    public void printRiskAssets() {
        for (Asset a : assets) {
            if (a instanceof RiskAssessable) {
                System.out.println(String.format("%s : Risk level %s", a.getSymbol(), ((RiskAssessable)a).getRiskLevel()));
            }
        }
    }

    public Asset getMostValuableAsset() {
        if (assets.isEmpty()) return null;
        Asset mostValue = assets.get(0);
        for (Asset a : assets) {
            if (a.calculateCurrentValue() > mostValue.calculateCurrentValue()) {
                mostValue = a;
            }
        }
        return mostValue;
    }

    public Map<String, Double> groupValueByType() {
        Map<String , Double> group = new HashMap<>();
        for (Asset a : assets) {
            if (group.containsKey(a.getType())) {
                group.put(a.getType(), group.get(a.getType()) + a.calculateCurrentValue());
            }
            else {
                group.put(a.getType(), a.calculateCurrentValue());
            }
        }
        return group;
    }

    

    
}
