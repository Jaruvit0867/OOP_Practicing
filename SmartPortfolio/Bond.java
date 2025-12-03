package SmartPortfolio;

public class Bond extends Asset {
    private double interestRate;
    private int quantity;

    public Bond(String symbol, double marketPrice, double bondInterestRate, int bondQuantity) {
        super(symbol, marketPrice);
        interestRate = bondInterestRate;
        quantity = bondQuantity;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public int getQuantity() {
        return quantity;
    }

    @Override
    public double calculateCurrentValue() {
        return (getMarketPrice() * quantity) * (1 + interestRate);
    }

    @Override
    public String getType() {
        return "Bond";
    }
    
}
