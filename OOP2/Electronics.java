package OOP2;

public class Electronics extends Product {
    private String brand;
    private int warrantyMonths;

    public Electronics(String name, double price, String productBrand, int productWarranty_Months) {
        super(name, price);
        brand = productBrand;
        warrantyMonths = productWarranty_Months;
    }

    @Override
    public void getInfo() {
        System.out.println(String.format("Electronic :%s (%s), Price :%.2f, Warranty: %s months", getName(), brand, getPrice(), warrantyMonths));
    }
}
