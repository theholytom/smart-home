package cz.cvut.fel.omo.models.appliance;

import cz.cvut.fel.omo.models.events.Event;

import java.util.List;

public class SmellSensor extends Appliance {
    private int smellLevel;
    @Override
    public void turnOn() {

    }

    @Override
    public void turnOff() {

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

    @Override
    public List<Event> generateEvents() {
        return null;
    }
}
