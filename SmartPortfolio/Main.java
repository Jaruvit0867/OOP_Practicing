package SmartPortfolio;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        PortfolioManager myPort = new PortfolioManager();

        myPort.addAsset(new Stock("OR", 20.5, 1000));     
        myPort.addAsset(new Stock("DELTA", 900.0, 10));  
        myPort.addAsset(new Cryptocurrency("ETH", 80000.0, 0.5));
        myPort.addAsset(new Bond("GOV24", 1000.0, 0.03, 50));
        myPort.addAsset(new Cryptocurrency("BTC", 3000000.0, 0.2));

        System.out.println("Total Value: " + myPort.getTotalPortfolioValue());
        
        System.out.println("\n--- Risky Assets ---");
        myPort.printRiskAssets();

        Asset best = myPort.getMostValuableAsset();
        System.out.println("\nBest Asset: " + best.getInfo());

        Map<String, Double> grouped = myPort.groupValueByType();
        System.out.println(grouped);

    }
}
