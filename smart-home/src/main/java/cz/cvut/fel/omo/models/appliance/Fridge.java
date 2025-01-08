package cz.cvut.fel.omo.models.appliance;


import cz.cvut.fel.omo.CentralSystem;
import cz.cvut.fel.omo.models.House;
import cz.cvut.fel.omo.models.events.Event;
import cz.cvut.fel.omo.models.others.FridgeItem;
import cz.cvut.fel.omo.patterns.factory.EventFactory;
import lombok.Getter;
import lombok.Setter;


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
            Event event = EventFactory.getInstance().createFridgeLowFoodEvent(this);
            CentralSystem.getInstance().getEventPool().addEvent(event);
            System.out.println("Fridge is generating FRIDGE_LOW_FOOD event");
        }
    }

    @Override
    public void handleEvent(Event event) {

    }

    public void addFood(FridgeItem food) {
        fridgeContents.add(food);
    }

    public void addFoods(List<FridgeItem> foods) {
        fridgeContents.addAll(foods);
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
