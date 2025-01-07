package cz.cvut.fel.omo.models.appliance;

import cz.cvut.fel.omo.models.events.Event;

import java.util.List;

public class Dishwasher extends Appliance {

    // asi by se dalo nastavit z jsonu
    private final int capacity = 10;
    private int currentLoad;
    @Override
    public void generateEvents() {
        return;
    }

    @Override
    public void handleEvent(Event event) {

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
