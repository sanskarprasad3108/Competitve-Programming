class Cashier {
    private final int n;
    private final double discountMultiplier;
    private final int[] priceMap;
    private int customerCount;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discountMultiplier = (100.0 - discount) / 100.0;
        this.priceMap = new int[201];
        this.customerCount = 0;

        for (int i = 0; i < products.length; i++) {
            priceMap[products[i]] = prices[i];
        }
    }
    
    public double getBill(int[] product, int[] amount) {
        customerCount++;
        double total = 0;

        for (int i = 0; i < product.length; i++) {
            total += priceMap[product[i]] * amount[i];
        }

        if (customerCount % n == 0) {
            total *= discountMultiplier;
        }

        return total;
    }
}