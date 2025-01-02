package cz.cvut.fel.omo.models.appliance;


import cz.cvut.fel.omo.models.House;
import cz.cvut.fel.omo.models.events.Event;
import cz.cvut.fel.omo.models.others.FridgeItem;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
public class Fridge extends Appliance {

    private List<FridgeItem> fridgeContents;
    private List<FridgeItem> expiredFood;
    private boolean lowFoodReported = false;

    public Fridge() {
        this.fridgeContents = new ArrayList<>();
        this.expiredFood = new ArrayList<>();
    }


    // TEORETICKY BY SLO TOHLE DAT DO takeOutFood()
    @Override
    public void generateEvents() {
        if (fridgeContents.size() < 5 || !this.lowFoodReported) {
            House.addEvent(new Event(Event.EventType.FRIDGE_LOW_FOOD, this, null, null, Event.Priority.CRITICAL, 0));
            this.lowFoodReported = true;
            System.out.println("Fridge is generating FRIDGE_LOW_FOOD event");
        }
    }

    public void updateFridgeItems() {
        // ulož dnešní datum
        LocalDate now = LocalDate.now();

        // projdi lednici a vytvoř
        for (FridgeItem item : fridgeContents) {

            // pokud je jidlo prosle, pridej ho do listu expired food
            if (item.getExpiry().isBefore(now) ) {
                expiredFood.add(item);
            }
        }

        //pokud je v expired food listu nejake fridgeItem -> vytvoř event
        if (!fridgeContents.isEmpty()) {
            House.addEvent(new Event(Event.EventType.FRIDGE_FOOD_EXPIRED, this, null, null, Event.Priority.LOW, 0));
            System.out.println("Fridge is generating FRIDGE_FOOD_EXPIRED event");
        }
    }

    public void addFood(FridgeItem food) {
        // pokusime se najit jidlo v lednicce se stejnym nazvem
        FridgeItem foodInFridge = fridgeContents.stream().filter(f -> f.getName().equals(food.getName())).findFirst().orElse(null);

        if (foodInFridge == null) {
            // pokud jidlo v lednicce neni, pridame ho
            fridgeContents.add(food);
        } else {
            // pokud jidlo v lednicce je, pricteme k nemu mnozstvi
            foodInFridge.setQuantity(foodInFridge.getQuantity() + food.getQuantity());
        }

        // pokud pocet polozek v lednici presahne 5 -> nastavit ze neni reportovano malo jidla
        if (fridgeContents.size() ==  5) {
            this.lowFoodReported = false;
        }
    }

    public boolean takeOutFood(FridgeItem food, int quantity) {
        // zkontrolovat, jestli je dostatek jidla - odecist pocet a vratit true, pokud ano, jinak false
        FridgeItem foodInFridge = fridgeContents.stream().filter(f -> f.getName().equals(food.getName())).findFirst().orElse(null);

        if (foodInFridge == null) {
            return false;
        }

        if (foodInFridge.getQuantity() < quantity) {
            return false;
        }

        foodInFridge.setQuantity(foodInFridge.getQuantity() - quantity);
        return true;
    }
}
