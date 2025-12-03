package SmartPortfolio;

public class Cryptocurrency extends Asset implements RiskAssessable {
    private double coinAmount;

    public Cryptocurrency(String symbol, double marketPrice, double cryptoCoinAmount) {
        super(symbol, marketPrice);
        coinAmount = cryptoCoinAmount;
    }

    public double getCoinAmount() {
        return coinAmount;
    }

    @Override
    public double calculateCurrentValue() {
        return getMarketPrice() * coinAmount;
    }

    @Override
    public int getRiskLevel() {
        return 9;
    }

    @Override
    public String getType() {
        return "Cryptocurrency";
    }
}
