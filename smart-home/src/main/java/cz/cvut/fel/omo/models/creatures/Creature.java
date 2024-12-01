package cz.cvut.fel.omo.models.creatures;

import cz.cvut.fel.omo.models.enums.Sex;
import cz.cvut.fel.omo.models.events.Event;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public abstract class Creature {

    private boolean alive = true;

    private int age = 0;

    private boolean sleeping = false;

    private Sex sex;

    private Event currentEvent;
}
