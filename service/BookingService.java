package service;

import booking.Booking;
import booking.BookingItem;
import booking.Customer;
import discounts.DiscountStrategy;
import errors.PaymentFailedException;
import storage.BookingRepository;
import refunds.RefundPolicy;
import notifications.NotificationChannel;
import payment.Payable;
import payment.Refundable;
import events.Event;

public class BookingService {
    private final BookingRepository repository;
    private final RefundPolicy refundPolicy;
    private final NotificationChannel channel;
    private int counter;

    public BookingService(BookingRepository repository, RefundPolicy refundPolicy, NotificationChannel channel) {
        this.repository = repository;
        this.refundPolicy = refundPolicy;
        this.channel = channel;
    }

    public Booking createBooking(Customer customer) {
        counter++;
        Booking booking = new Booking("B" + counter, customer);
        repository.save(booking);
        return booking;
    }

    public void addItem(String bookingId, Event event, int quantity) {
        Booking booking = repository.findById(bookingId);
        BookingItem item = new BookingItem(event, quantity);
        booking.addItem(item);
    }

    public void applyDiscount(String bookingId, DiscountStrategy discount) {
        Booking booking = repository.findById(bookingId);
        booking.setDiscount(discount);
    }

    public double checkout(String bookingId, Payable payment) {
        Booking booking = repository.findById(bookingId);
        if (booking.isPaid()) {
            throw new IllegalStateException("Booking is already paid");
        }
        double total = booking.getTotalAfterDiscount();
        if (!payment.pay(total)) {
            throw new PaymentFailedException("Payment failed for booking " + bookingId);
        }
        booking.markPaid(total);
        channel.send(booking.getCustomer().getName(), "Thank you for your payment");
        return total;
    }

    public void cancel(String bookingId, Refundable refundable) {
        Booking booking = repository.findById(bookingId);
        if (!booking.isPaid() || booking.isCancelled()) {
            throw new IllegalStateException("Booking is not paid or already cancelled");
        }
        double refundAmount = refundPolicy.calculateRefund(booking.getAmountPaid());
        refundable.refund(refundAmount);
        booking.cancel();
        channel.send(booking.getCustomer().getName(), "Booking cancelled successfully");
    }
}