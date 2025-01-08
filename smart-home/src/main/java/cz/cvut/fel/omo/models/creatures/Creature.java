package cz.cvut.fel.omo.models.creatures;

import cz.cvut.fel.omo.models.Area;
import cz.cvut.fel.omo.models.Room;
import cz.cvut.fel.omo.models.events.Event;
import cz.cvut.fel.omo.models.interfaces.EventGenerator;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
public abstract class Creature implements EventGenerator {
    private int age = 0;
    private Area area;

    private List<Event> events = new ArrayList<>();
    public void update(List<Event> events) {
        this.events.addAll(events);
    }

    public abstract void handleEvent(Event event);

    public abstract void findAnActivity();

    public abstract boolean isAvailable();
}
