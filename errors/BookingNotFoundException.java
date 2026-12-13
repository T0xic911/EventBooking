package errors;

public class BookingNotFoundException extends RuntimeException {
    public BookingNotFoundException(String name) {
        super(name);
    }
}