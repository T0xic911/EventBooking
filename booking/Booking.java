package booking;

import java.util.ArrayList;
import discounts.NoDiscount;
import discounts.DiscountStrategy;

public class Booking {
    private final String bookingId;
    private final Customer customer;
    private ArrayList<BookingItem> items;
    private DiscountStrategy discount;
    private boolean paid, cancelled;
    private double amountPaid;

    public Booking(String bookingId, Customer customer) {
        if (bookingId == null || bookingId.trim().isEmpty() || customer == null) {
            throw new IllegalArgumentException("Fields cannot be empty");
        }
        this.bookingId = bookingId;
        this.customer = customer;
        items = new ArrayList<>();
        discount = new NoDiscount();
    }

    public void addItem(BookingItem item) {
        if (item == null) {
            throw new IllegalArgumentException("Item cannot be null!");
        }
        items.add(item);
    }

    public void setDiscount(DiscountStrategy discount) {
        if (discount == null) {
            throw new IllegalArgumentException("discount cannot be null!");
        }
        this.discount = discount;
    }

    public double getOriginalTotal() {
        double total = 0;
        for (BookingItem item : items) {
            total += item.getSubTotal();
        }
        return total;
    }

    public double getTotalAfterDiscount() {
        return discount.apply(getOriginalTotal());
    }

    public void markPaid(double amount) {
        if (paid) {
            throw new IllegalStateException("Already Paid.");
        }
        paid = true;
        amountPaid = amount;
    }

    public void cancel() {
        if (!paid || cancelled) {
            throw new IllegalStateException("Not Paid or Cancelled");
        }

        cancelled = true;
    }

    public String getBookingId() {
        return bookingId;
    }

    public Customer getCustomer() {
        return customer;
    }

    public double getAmountPaid() {
        return amountPaid;
    }

    public boolean isPaid() {
        return paid;
    }

    public boolean isCancelled() {
        return cancelled;
    }
}