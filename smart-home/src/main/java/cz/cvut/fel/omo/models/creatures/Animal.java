package cz.cvut.fel.omo.models.creatures;

import cz.cvut.fel.omo.loggers.SimulationLogger;
import cz.cvut.fel.omo.models.House;
import cz.cvut.fel.omo.models.enums.AnimalType;
import cz.cvut.fel.omo.models.events.Event;
import cz.cvut.fel.omo.models.managers.TimeManager;
import lombok.Getter;
import lombok.Setter;

import java.util.Objects;

@Setter
@Getter
public class Animal extends Creature {
    private AnimalType type;

    public Animal(String name, AnimalType type) {
        super(name);
        this.type = type;
    }

    public void handleEvent(Event event) {
        // Just a simple if statement because of just one event type
        if (Objects.requireNonNull(event.getType()) == Event.EventType.PERSON_DEPRESSED) {
            Person person = (Person) event.getSource();

            // We set the mood of the person to 100
            person.setMood(100);

            // We set the end tick of the event
            event.setEndTick(TimeManager.getInstance().getCurrentTick());

            // We set that the event was handled by this object
            event.setTarget(this);

            // We log the event
            SimulationLogger.getInstance().logEventHandle(event);
        }
    }

    @Override
    public void findAnActivity() {

    }

    @Override
    public boolean isAvailable() {
        return false;
    }

    @Override
    public void generateEvents() {

    }
}
