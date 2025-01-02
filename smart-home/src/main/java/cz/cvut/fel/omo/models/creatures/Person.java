package cz.cvut.fel.omo.models.creatures;

import cz.cvut.fel.omo.models.enums.PersonType;
import cz.cvut.fel.omo.models.appliance.Fridge;
import cz.cvut.fel.omo.models.events.Event;
import cz.cvut.fel.omo.models.others.FridgeItem;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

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
                FridgeItem food = new FridgeItem("Apple", 2, LocalDate.of(2025, 3, 1));
                fridge.addFood(food);
                break;
            default:
                System.out.println("Person is handling unknown event");
        }
    }
}
