package cz.cvut.fel.omo.models.equipment.appliance;

import cz.cvut.fel.omo.models.equipment.appliance.Appliance;
import cz.cvut.fel.omo.models.events.Event;
import cz.cvut.fel.omo.models.interfaces.DeviceControlAPI;
import cz.cvut.fel.omo.models.interfaces.EventGenerator;

import java.util.List;

public class Dishwasher extends Appliance implements EventGenerator, DeviceControlAPI {

    // asi by se dalo nastavit z jsonu
    private final int capacity = 10;
    private int currentLoad;
    @Override
    public List<Event> generateEvents() {
        return null;
    }

    @Override
    public void turnOn() {

    }

    @Override
    public void turnOff() {

    }

    public void loadDish() {
        if (currentLoad < capacity) {
            currentLoad++;
        }
    }

    public void unloadDish() {
        if (currentLoad > 0) {
            currentLoad--;
        }
    }

    public void unloadAllDishes() {
        currentLoad = 0;
    }
}
