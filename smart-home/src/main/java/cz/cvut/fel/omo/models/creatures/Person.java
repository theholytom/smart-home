package cz.cvut.fel.omo.models.creatures;

import cz.cvut.fel.omo.models.enums.PersonType;
import cz.cvut.fel.omo.models.appliance.Fridge;
import cz.cvut.fel.omo.models.events.Event;
import cz.cvut.fel.omo.models.others.Food;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class Person extends Creature {

    private String firstName;

    private String lastName;

    private PersonType type;

    public void handleEvent(Event event) {

        // pokud osoba nesplnuje minimalni vek pro event -> nemuze event odbavit
        if (this.getAge() < event.getRequiredAge()) return;


        switch (event.getType()) {
            case FRIDGE_LOW_FOOD:
                System.out.println("Person is handling event: " + event.getType());
                Fridge fridge = (Fridge) event.getSource();
                Food food = new Food("Apple", 2);
                fridge.addFood(food);
                break;
            default:
                System.out.println("Person is handling unknown event");
        }
    }
}
