package discounts;

public class PercentageDiscount implements DiscountStrategy {
    private final double percentage;

    public PercentageDiscount(double percentage) {
        if (percentage < 0 || percentage > 1) {
            throw new IllegalArgumentException("Percentage Value must be between 0 AND 1");
        }
        this.percentage = percentage;
    }

    @Override
    public double apply(double total) {
        return (total - (total * percentage));
    }
}