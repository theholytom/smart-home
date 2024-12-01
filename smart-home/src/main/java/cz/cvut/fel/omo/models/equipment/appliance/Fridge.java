package cz.cvut.fel.omo.models.equipment.appliance;

import cz.cvut.fel.omo.models.interfaces.DeviceDataCollectionAPI;
import cz.cvut.fel.omo.models.others.Food;
import cz.cvut.fel.omo.models.events.Event;
import cz.cvut.fel.omo.models.interfaces.DeviceControlAPI;
import cz.cvut.fel.omo.models.interfaces.EventGenerator;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
public class Fridge extends Appliance implements DeviceControlAPI, DeviceDataCollectionAPI, EventGenerator {

    private List<Food> foodList;
    @Override
    public void turnOn() {
    }

    @Override
    public void turnOff() {
    }

    @Override
    public List<Event> generateEvents() {
        return null;
    }

    public void addFood(Food food) {
        // pokusime se najit jidlo v lednicce se stejnym nazvem
        Food foodInFridge = foodList.stream().filter(f -> f.getName().equals(food.getName())).findFirst().orElse(null);

        if (foodInFridge == null) {
            // pokud jidlo v lednicce neni, pridame ho
            foodList.add(food);
        } else {
            // pokud jidlo v lednicce je, pricteme k nemu mnozstvi
            foodInFridge.setQuantity(foodInFridge.getQuantity() + food.getQuantity());
        }
    }

    public boolean takeOutFood(Food food, int quantity) {
        // zkontrolovat, jestli je dostatek jidla - odecist pocet a vratit true, pokud ano, jinak false
        Food foodInFridge = foodList.stream().filter(f -> f.getName().equals(food.getName())).findFirst().orElse(null);

        if (foodInFridge == null) {
            return false;
        }

        if (foodInFridge.getQuantity() < quantity) {
            return false;
        }

        foodInFridge.setQuantity(foodInFridge.getQuantity() - quantity);
        return true;
    }

    @Override
    public double getElectricityConsumption() {
        return 0;
    }

    @Override
    public double getGasConsumption() {
        return 0;
    }

    @Override
    public double getWaterConsumption() {
        return 0;
    }

    @Override
    public double getFunctionality() {
        return 0;
    }
}
