class Cashier {
    private int n;
    private int discount;
    private int count;
    private int[] prices;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        this.count = 0;
        this.prices = new int[2001];

        for (int i = 0; i < products.length; i++) {
            this.prices[products[i]] = prices[i];
        }
    }

    public double getBill(int[] product, int[] amount) {
        double total = 0;

        for (int i = 0; i < product.length; i++) {
            total += (double) prices[product[i]] * amount[i];
        }

        count++;

        if (count % n == 0) {
            total = total * (100 - discount) / 100.0;
        }

        return total;
    }
}