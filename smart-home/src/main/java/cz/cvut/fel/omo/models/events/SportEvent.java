package cz.cvut.fel.omo.models.events;

import lombok.AllArgsConstructor;

import java.util.Date;

public class SportEvent extends Event {
    private String sportType;
    private int duration;

    public SportEvent(EventType type, Object source, Object target, Date time, Priority priority) {
        super(type, source, target, time, priority);
    }
}
