package events;

import java.util.ArrayList;

public class EventCatalog {
    private final ArrayList<Event> events;

    public EventCatalog() {
        events = new ArrayList<>();
    }

    public Event findEvent(String code) {
        for (Event event : events) {
            if (event.getEventCode().equals(code)) {
                return event;
            }
        }
        return null;
    }

    public void addEvent(Event event) {
        if (event == null) {
            throw new IllegalArgumentException("Event cannot be null!");
        }
        if (findEvent(event.getEventCode()) != null) {
            throw new IllegalArgumentException("Event code already exists!");
        }
        events.add(event);
    }
}