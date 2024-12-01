package cz.cvut.fel.omo.models.appliance;

import cz.cvut.fel.omo.models.events.Event;

import java.util.List;

public class Light extends Appliance {

    // zvysit inteznitu svetla v mistnosti procentualne
    @Override
    public void turnOn() {
        getRoom().setLightIntensity(getRoom().getLightIntensity() + 10);
    }

    // snizim procentualne intenzitu svetla v mistnosti, muzu se pak orientovat podle otevrenych oken atd
    @Override
    public void turnOff() {
        getRoom().setLightIntensity(getRoom().getLightIntensity() - 10);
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
