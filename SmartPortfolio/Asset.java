package SmartPortfolio;

public abstract class Asset {
    private String symbol;
    private double marketPrice;

    public Asset(String assetSymbol, double assetMarketPrice) {
        symbol = assetSymbol;
        marketPrice = assetMarketPrice;
    }

    public String getSymbol() {
        return symbol;
    }

    public double getMarketPrice() {
        return marketPrice;
    }

    abstract double calculateCurrentValue();

    abstract String getType();

    public String getInfo() {
        return String.format("Name %s: %s", symbol, marketPrice);
    }
}
