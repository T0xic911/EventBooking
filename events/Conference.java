package events;

public class Conference extends Event {
    private int days;
    private double mealFeePerDay;

    public Conference(double basePrice, String eventCode, String title, int days, double mealFeePerDay) {
        super(basePrice, eventCode, title);
        setDays(days);
        setMealFeePerDay(mealFeePerDay);
    }

    public int getDays() {
        return days;
    }

    public void setDays(int days) {
        if (days <= 0) {
            throw new IllegalArgumentException("Days must be greater than 0!");
        }
        this.days = days;
    }

    public double getMealFeePerDay() {
        return mealFeePerDay;
    }

    public void setMealFeePerDay(double mealFeePerDay) {
        if (mealFeePerDay < 0) {
            throw new IllegalArgumentException("Fee must be Positive number or zero!");
        }
        this.mealFeePerDay = mealFeePerDay;
    }

    @Override
    public double calculateTicketPrice() {
        return getBasePrice() + (days * mealFeePerDay);
    }
}