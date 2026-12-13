package storage;

import java.util.ArrayList;
import booking.Booking;

public interface BookingRepository {
    void save(Booking booking);

    Booking findById(String id);

    ArrayList<Booking> findAll();
}