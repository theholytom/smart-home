package cz.cvut.fel.omo.models.events;

import java.time.LocalDateTime;
import java.util.Date;

public class Event {
    private EventType type;
    private Object source;
    private Object target;
    private Date time;
    private Priority priority;

    public enum EventType {
        FRIDGE_LOW_FOOD
    }

    public enum Priority {
        LOW,
        MEDIUM,
        HIGH,
        CRITICAL
    }
}
