package cz.cvut.fel.omo.models.equipment.appliance;

import cz.cvut.fel.omo.models.events.Event;
import cz.cvut.fel.omo.models.interfaces.DeviceControlAPI;
import cz.cvut.fel.omo.models.interfaces.DeviceDataCollectionAPI;
import cz.cvut.fel.omo.models.interfaces.EventGenerator;

import java.util.List;

public class Light extends Appliance implements DeviceDataCollectionAPI, EventGenerator, DeviceControlAPI {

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
