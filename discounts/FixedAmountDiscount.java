package discounts;

public class FixedAmountDiscount implements DiscountStrategy {
    private final double amount;

    public FixedAmountDiscount(double amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Amount must be positive number");
        }
        this.amount = amount;
    }

    @Override
    public double apply(double total) {
        if (amount <= total) {
            return total - amount;
        }
        return 0;
    }
}