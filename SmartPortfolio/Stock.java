package SmartPortfolio;

public class Stock extends Asset implements RiskAssessable {
    private int volume;

    public Stock(String symbol, double marketPrice, int stockVolume) {
        super(symbol, marketPrice);
        volume = stockVolume;
    }

    public int getVolume() {
        return volume;
    }

    @Override
    public double calculateCurrentValue() {
        return getMarketPrice() * volume;
    }

    @Override
    public int getRiskLevel() {
        return 6;
    }

    @Override
    public String getType() {
        return "Stock";
    }
}
