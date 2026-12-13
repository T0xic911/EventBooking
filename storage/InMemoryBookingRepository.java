package storage;

import java.util.ArrayList;
import booking.Booking;

import errors.BookingNotFoundException;

public class InMemoryBookingRepository implements BookingRepository {
    private final ArrayList<Booking> bookings;

    public InMemoryBookingRepository() {
        bookings = new ArrayList<>();
    }

    @Override
    public Booking findById(String id) {
        for (Booking booking : bookings) {
            if (booking.getBookingId().equals(id)) {
                return booking;
            }
        }
        throw new BookingNotFoundException(id);
    }

    @Override
    public ArrayList<Booking> findAll() {
        return bookings;
    }

    @Override
    public void save(Booking booking) {
        bookings.add(booking);
    }
}