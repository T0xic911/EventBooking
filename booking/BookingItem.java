package booking;

import events.Event;

public class BookingItem {
    private final Event event;
    private final int quantity;

    public BookingItem(Event event, int quantity) {
        if (event == null) {
            throw new IllegalArgumentException("Fields cannot be empty!!");
        }
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than 0!");
        }
        this.event = event;
        this.quantity = quantity;

    }

    public Event getEvent() {
        return event;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getSubTotal() {
        return event.calculateTicketPrice() * quantity;
    }
}