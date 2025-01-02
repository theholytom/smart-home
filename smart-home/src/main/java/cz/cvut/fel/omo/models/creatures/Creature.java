package cz.cvut.fel.omo.models.creatures;

import cz.cvut.fel.omo.models.Room;
import cz.cvut.fel.omo.models.events.Event;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
public abstract class Creature {
    private int age = 0;
    private Room room;

    private List<Event> events = new ArrayList<>();
    public void update(List<Event> events) {
        this.events.addAll(events);
    }

    public void tick() {
        // Sort events by priority
        events.sort((e1, e2) -> e2.getPriority().compareTo(e1.getPriority()));

        // Process first event
        if (!events.isEmpty()) {
            handleEvent(events.getFirst());
            events.removeFirst();
        }
    }

    public abstract void handleEvent(Event event);
}
