package cz.cvut.fel.omo.models.creatures;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public abstract class Creature {

    private boolean alive = true;

    private int age = 0;

    private boolean sleeping = false;

    private Sex sex;
}
