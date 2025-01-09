package cz.cvut.fel.omo.models.events;

import cz.cvut.fel.omo.models.creatures.Person;
import cz.cvut.fel.omo.models.managers.TimeManager;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import javax.swing.*;

@AllArgsConstructor
@Getter
@Setter
public class Event {
    private EventType type;
    private Object source;
    private Object target;
    private int startTick;
    private int endTick;
    private Priority priority;
    private EventTargetType targetType;

    public Event(EventType type, Object source, Object target, int startTick, Priority priority, EventTargetType targetType) {
        this.type = type;
        this.source = source;
        this.target = target;
        this.startTick = startTick;
        this.priority = priority;
        this.targetType = targetType;
        this.endTick = -1;
    }

    public enum EventType {
        FRIDGE_LOW_FOOD("Fridge Low Food"),
        FRIDGE_FOOD_EXPIRED("Fridge Food Expired"),
        SMOKE_DETECTED("Smoke Detected"),
        HIGH_ROOM_TEMPERATURE("High Room Temperature"),
        LOW_ROOM_TEMPERATURE("Low Room Temperature"),
        PERSON_HUNGRY("Person Hungry"),
        PERSON_TOILET("Person Toilet"),
        SMELL_DETECTED("Smell Detected"),
        DARK_OUTSIDE("Dark Outside"),
        LIGHT_OUTSIDE("Light Outside"),
        RAIN_STARTED("Rain Started"),
        RAIN_ENDED("Rain Ended"),
        LOW_AIR_QUALITY("Low Air Quality"),
        AIR_QUALITY_OK("Air Quality OK"),
        NEW_MAIL("New Mail"),
        PERSON_DEPRESSED("Person Depressed"),
        APPLIANCE_BROKEN("Appliance Broken"),
        BUY_NEW_APPLIANCE("Buy New Appliance");

        private final String displayName;

        EventType(String displayName) {
            this.displayName = displayName;
        }

        @Override
        public String toString() {
            return this.displayName;
        }
    }

    public enum EventTargetType {
        PERSON,
        ANIMAL,
        APPLIANCE
    }

    public enum Priority {
        LOW,
        MEDIUM,
        HIGH,
        CRITICAL
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Event event)) {
            return false;
        }
        return this.type == event.type && this.source == event.source && this.target == event.target;
    }

    public boolean isActive() {
        return endTick <= TimeManager.getInstance().getCurrentTick();
    }
}
