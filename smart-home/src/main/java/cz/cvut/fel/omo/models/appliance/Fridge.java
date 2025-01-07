package cz.cvut.fel.omo.models.appliance;


import cz.cvut.fel.omo.CentralSystem;
import cz.cvut.fel.omo.models.House;
import cz.cvut.fel.omo.models.events.Event;
import cz.cvut.fel.omo.models.others.FridgeItem;
import lombok.Getter;
import lombok.Setter;

import javax.swing.text.html.Option;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Getter
@Setter
public class Fridge extends Appliance {

    private List<FridgeItem> fridgeContents;
    private List<FridgeItem> expiredFood;
    private boolean lowFoodReported = false;
    private boolean beingFilled = false;

    public Fridge() {
        this.fridgeContents = new ArrayList<>();
        this.expiredFood = new ArrayList<>();
    }


    // TEORETICKY BY SLO TOHLE DAT DO takeOutFood()
    @Override
    public void generateEvents() {
        if (fridgeContents.size() < 5 && !beingFilled) {
            CentralSystem.getInstance().getEventPool().addEvent(new Event(Event.EventType.FRIDGE_LOW_FOOD, this, null, null, Event.Priority.CRITICAL, 0));
            System.out.println("Fridge is generating FRIDGE_LOW_FOOD event");
        }
    }

    @Override
    public void handleEvent(Event event) {

    }

    public void addFood(FridgeItem food) {
        fridgeContents.add(food);
    }

    public Optional<FridgeItem> takeOutFood() {
        // Take out food
        if (!fridgeContents.isEmpty()) {
            FridgeItem food = fridgeContents.getFirst();
            fridgeContents.remove(food);
            return Optional.of(food);
        }
        else {
            return Optional.empty();
        }
    }
}
