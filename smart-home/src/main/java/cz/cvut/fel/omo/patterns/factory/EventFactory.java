package cz.cvut.fel.omo.patterns.factory;

import cz.cvut.fel.omo.CentralSystem;
import cz.cvut.fel.omo.models.appliance.Mailbox;
import cz.cvut.fel.omo.models.appliance.Window;
import cz.cvut.fel.omo.models.appliance.Fridge;
import cz.cvut.fel.omo.models.appliance.sensor.AirQualitySensor;
import cz.cvut.fel.omo.models.creatures.Person;
import cz.cvut.fel.omo.models.events.Event;
import cz.cvut.fel.omo.models.managers.TimeManager;

public class EventFactory {
    private static EventFactory instance;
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

    public Event createHungerEvent(Person person, int hungerLevel) {
        Event.Priority priority = (hungerLevel > 100) ? Event.Priority.CRITICAL : Event.Priority.HIGH;
        return new Event(
                Event.EventType.PERSON_HUNGRY,
                person,
                person,
                TimeManager.getInstance().getCurrentTick(),
                priority
        );
    }

    public Event createToiletEvent(Person person, int toiletNeed) {
        Event.Priority priority = (toiletNeed > 80) ? Event.Priority.CRITICAL : Event.Priority.HIGH;
        return new Event(
                Event.EventType.PERSON_TOILET,
                person,
                person,
                TimeManager.getInstance().getCurrentTick(),
                priority
        );
    }

    public Event createFridgeLowFoodEvent(Fridge fridge) {
        return new Event(
                Event.EventType.FRIDGE_LOW_FOOD,
                fridge,
                null,
                TimeManager.getInstance().getCurrentTick(),
                Event.Priority.HIGH
        );
    }

    public Event createLowAirQualityEvent(AirQualitySensor airQualitySensor, Window window) {
        return new Event(
                Event.EventType.LOW_AIR_QUALITY,
                airQualitySensor,
                window,
                TimeManager.getInstance().getCurrentTick(),
                Event.Priority.LOW
        );
    }

    public Event createAirQualityOkEvent(AirQualitySensor airQualitySensor, Window window) {
        return new Event(
                Event.EventType.AIR_QUALITY_OK,
                airQualitySensor,
                window,
                TimeManager.getInstance().getCurrentTick(),
                Event.Priority.LOW
        );
    }

    public Event createNewMailEvent(Mailbox mailbox) {
        return new Event(
                Event.EventType.NEW_MAIL,
                mailbox,
                null,
                TimeManager.getInstance().getCurrentTick(),
                Event.Priority.LOW
        );
    }
}