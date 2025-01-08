package cz.cvut.fel.omo.models.creatures;

import cz.cvut.fel.omo.models.Area;
import cz.cvut.fel.omo.models.Room;
import cz.cvut.fel.omo.models.events.Event;
import cz.cvut.fel.omo.models.interfaces.EventGenerator;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
public abstract class Creature implements EventGenerator {
    protected String name;
    protected Area area;

    public Creature(String name) {
        this.name = name;
    }

    public abstract void handleEvent(Event event);

    public abstract void findAnActivity();

    public abstract boolean isAvailable();
}
