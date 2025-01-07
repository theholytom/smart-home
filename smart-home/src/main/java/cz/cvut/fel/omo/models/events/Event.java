package cz.cvut.fel.omo.models.events;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.Date;

@AllArgsConstructor
@Getter
@Setter
public class Event {
    private EventType type;
    private Object source;
    private Object target;
    private Date time;
    private Priority priority;
    private int requiredAge;

    public enum EventType {
        FRIDGE_LOW_FOOD,
        FRIDGE_FOOD_EXPIRED,
        SMOKE_DETECTED,
        BAD_SMELL_DETECTED,
        HIGH_ROOM_TEMPERATURE,
        LOW_ROOM_TEMPERATURE,
        PERSON_HUNGRY,
        PERSON_TOILET,
        SMELL_DETECTED,
    }

    public enum Priority {
        LOW,
        MEDIUM,
        HIGH,
        CRITICAL
    }
}
