package iuh.fit;

public class Main {
    public static void main(String[] args) {
        StockMarket appleStock = new StockMarket("AAPL");

        Observer inv1 = new Investor("An");
        Observer inv2 = new Investor("Bình");

        appleStock.attach(inv1);
        appleStock.attach(inv2);

        appleStock.setPrice(150.0);
        appleStock.setPrice(155.5);
    }
}
