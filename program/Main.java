package program;

import booking.Booking;
import booking.Customer;
import discounts.PercentageDiscount;
import errors.PaymentFailedException;
import events.Concert;
import events.EventCatalog;
import notifications.EmailNotification;
import notifications.SmsNotification;
import payment.CreditCardPayment;
import payment.WalletPayment;
import refunds.FullRefundPolicy;
import refunds.HalfRefundPolicy;
import service.BookingService;
import storage.InMemoryBookingRepository;

public class Main {

    public static void main(String[] args) {
        test1();
        System.out.println();
        test2();
        System.out.println();
        test3();
    }

    // Test 1: Normal booking (credit card, full refund, email)
    private static void test1() {
        System.out.println("===== Test 1: Normal booking =====");

        InMemoryBookingRepository repo = new InMemoryBookingRepository();
        BookingService service = new BookingService(repo, new FullRefundPolicy(), new EmailNotification());

        EventCatalog catalog = new EventCatalog();
        catalog.addEvent(new Concert(400, "CNC-01", "Rock Night", "Artist", 100));
        System.out.println("Ticket price: " + catalog.findEvent("CNC-01").calculateTicketPrice());

        Customer customer = new Customer("Ali", "ali@mail.com", "01000000000");
        CreditCardPayment card = new CreditCardPayment("1234567812345678");

        Booking booking = service.createBooking(customer);
        System.out.println("Booking created: " + booking.getBookingId());

        service.addItem(booking.getBookingId(), catalog.findEvent("CNC-01"), 2);
        service.applyDiscount(booking.getBookingId(), new PercentageDiscount(0.10));
        System.out.println("Original total: " + booking.getOriginalTotal());
        System.out.println("Total after discount: " + booking.getTotalAfterDiscount());

        System.out.println("--- Checkout ---");
        double paid = service.checkout(booking.getBookingId(), card);
        System.out.println("Total paid: " + paid + " | paid = " + booking.isPaid());

        System.out.println("--- Cancel ---");
        service.cancel(booking.getBookingId(), card);
        System.out.println("cancelled = " + booking.isCancelled());

        System.out.println("--- Cancel again ---");
        try {
            service.cancel(booking.getBookingId(), card);
        } catch (IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // Test 2: Swap test (wallet, half refund, SMS). Only the objects change.
    private static void test2() {
        System.out.println("===== Test 2: Swap test =====");

        InMemoryBookingRepository repo = new InMemoryBookingRepository();
        BookingService service = new BookingService(repo, new HalfRefundPolicy(), new SmsNotification());

        EventCatalog catalog = new EventCatalog();
        catalog.addEvent(new Concert(400, "CNC-01", "Rock Night", "Artist", 100));

        Customer customer = new Customer("Ali", "ali@mail.com", "01000000000");
        WalletPayment wallet = new WalletPayment(2000);

        Booking booking = service.createBooking(customer);
        service.addItem(booking.getBookingId(), catalog.findEvent("CNC-01"), 2);
        service.applyDiscount(booking.getBookingId(), new PercentageDiscount(0.10));
        System.out.println("Original total: " + booking.getOriginalTotal());
        System.out.println("Total after discount: " + booking.getTotalAfterDiscount());

        System.out.println("--- Checkout ---");
        double paid = service.checkout(booking.getBookingId(), wallet);
        System.out.println("Total paid: " + paid + " | wallet balance = " + wallet.getBalance());

        System.out.println("--- Cancel ---");
        service.cancel(booking.getBookingId(), wallet);
        System.out.println("cancelled = " + booking.isCancelled());

        System.out.println("--- Cancel again ---");
        try {
            service.cancel(booking.getBookingId(), wallet);
        } catch (IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // Test 3: Failed payment (wallet balance 100)
    private static void test3() {
        System.out.println("===== Test 3: Failed payment =====");

        InMemoryBookingRepository repo = new InMemoryBookingRepository();
        BookingService service = new BookingService(repo, new FullRefundPolicy(), new EmailNotification());

        EventCatalog catalog = new EventCatalog();
        catalog.addEvent(new Concert(400, "CNC-01", "Rock Night", "Artist", 100));

        Customer customer = new Customer("Ali", "ali@mail.com", "01000000000");
        WalletPayment wallet = new WalletPayment(100);

        Booking booking = service.createBooking(customer);
        service.addItem(booking.getBookingId(), catalog.findEvent("CNC-01"), 2);
        service.applyDiscount(booking.getBookingId(), new PercentageDiscount(0.10));
        System.out.println("Total after discount: " + booking.getTotalAfterDiscount());

        System.out.println("--- Checkout ---");
        try {
            service.checkout(booking.getBookingId(), wallet);
        } catch (PaymentFailedException e) {
            System.out.println("Error: " + e.getMessage());
        }
        System.out.println("paid = " + booking.isPaid() + " | wallet balance = " + wallet.getBalance());
    }
}