package cz.cvut.fel.omo.models.creatures;

import cz.cvut.fel.omo.models.enums.AnimalType;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class Animal extends Creature {

    private String name;

    private AnimalType type;

    public Animal(String name, AnimalType type) {
        super(name);
        this.type = type;
    }

    public void handleEvent(cz.cvut.fel.omo.models.events.Event event) {
    }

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
