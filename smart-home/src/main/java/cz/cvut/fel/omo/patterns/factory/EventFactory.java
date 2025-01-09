package cz.cvut.fel.omo.patterns.factory;

import cz.cvut.fel.omo.util.CentralSystem;
import cz.cvut.fel.omo.loggers.SimulationLogger;
import cz.cvut.fel.omo.models.appliance.*;
import cz.cvut.fel.omo.models.appliance.sensor.AirQualitySensor;
import cz.cvut.fel.omo.models.creatures.Person;
import cz.cvut.fel.omo.models.events.Event;
import cz.cvut.fel.omo.models.managers.TimeManager;

public class EventFactory {
    private static volatile EventFactory instance;
    private final CentralSystem centralSystem;

    private EventFactory() {
        this.centralSystem = CentralSystem.getInstance();
    }

    public static EventFactory getInstance() {
        if (instance == null) {
            synchronized (EventFactory.class) {
                if (instance == null) {
                    instance = new EventFactory();
                }
            }
        }
        return instance;
    }

    private Event createEvent(Event.EventType type, Object source, Object target, Event.Priority priority, Event.EventTargetType targetType) {
        Event event = new Event(
                type,
                source,
                target,
                TimeManager.getInstance().getCurrentTick(),
                priority,
                targetType
        );

        // Log all events
        SimulationLogger.getInstance().logEvent(event);

        return event;
    }

    public Event createFridgeLowFoodEvent(Fridge fridge) {
        return createEvent(
                Event.EventType.FRIDGE_LOW_FOOD,
                fridge,
                null,
                Event.Priority.HIGH,
                Event.EventTargetType.PERSON
        );
    }

    public Event createPersonDepressedEvent(Person person) {
        return createEvent(
                Event.EventType.PERSON_DEPRESSED,
                person,
                null,
                Event.Priority.HIGH,
                Event.EventTargetType.ANIMAL
        );
    }

    public Event createPersonHungryEvent(Person person, Event.Priority priority) {
        return createEvent(
                Event.EventType.PERSON_HUNGRY,
                person,
                person,
                priority,
                Event.EventTargetType.PERSON
        );
    }

    public Event createPersonToiletEvent(Person person, Event.Priority priority) {
        return createEvent(
                Event.EventType.PERSON_TOILET,
                person,
                person,
                priority,
                Event.EventTargetType.PERSON
        );
    }

    public Event createBrokenApplianceEvent(Appliance appliance) {
        return createEvent(
                Event.EventType.APPLIANCE_BROKEN,
                appliance,
                null,
                Event.Priority.HIGH,
                Event.EventTargetType.PERSON
        );
    }

    public Event createLowAirQualityEvent(AirQualitySensor sensor, Window window) {

        return createEvent(
                Event.EventType.LOW_AIR_QUALITY,
                sensor,
                window,
                Event.Priority.LOW,
                Event.EventTargetType.APPLIANCE
        );
    }

    public Event createAirQualityOkEvent(AirQualitySensor sensor, Window window) {
        return createEvent(
                Event.EventType.AIR_QUALITY_OK,
                sensor,
                window,
                Event.Priority.LOW,
                Event.EventTargetType.APPLIANCE
        );
    }

    public Event createNewMailEvent(Mailbox mailbox) {
        return createEvent(
                Event.EventType.NEW_MAIL,
                mailbox,
                null,
                Event.Priority.LOW,
                Event.EventTargetType.PERSON
        );
    }

    public Event createBuyNewApplianceEvent(Appliance appliance) {
        return createEvent(
                Event.EventType.BUY_NEW_APPLIANCE,
                appliance,
                null,
                Event.Priority.HIGH,
                Event.EventTargetType.PERSON
        );
    }
}