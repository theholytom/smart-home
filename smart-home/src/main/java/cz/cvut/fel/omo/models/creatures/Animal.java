package cz.cvut.fel.omo.models.creatures;

import cz.cvut.fel.omo.models.House;
import cz.cvut.fel.omo.models.enums.AnimalType;
import cz.cvut.fel.omo.models.events.Event;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class Animal extends Creature {
    private AnimalType type;

    public Animal(String name, AnimalType type) {
        super(name);
        this.type = type;
    }

    public void handleEvent(Event event) {
        System.out.println(name + " is handling event: " + event.getType());

        House house = House.getInstance();
        switch (event.getType()) {
            case PERSON_DEPRESSED -> {
                System.out.println(name + " is trying to cheer up the person");
                Person person = (Person) event.getSource();
                person.setMood(100);
            }
        }
    }

    public void findAnActivity() {
    }

    @Override
    public boolean isAvailable() {
        return true;
    }

    @Override
    public void generateEvents() {

    }
}
