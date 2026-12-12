package events;

public abstract class Event {
    private final double basePrice;
    private final String eventCode;
    private final String title;

    protected Event(double basePrice, String eventCode, String title) {
        if (basePrice < 0) {
            throw new IllegalArgumentException("Base price cannot be negative");
        }
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Title cannot be empty");
        }
        this.basePrice = basePrice;
        this.eventCode = eventCode;
        this.title = title;
    }

    public double getBasePrice() {
        return basePrice;
    }

    public String getEventCode() {
        return eventCode;
    }

    public String getTitle() {
        return title;
    }

    public abstract double calculateTicketPrice();
}