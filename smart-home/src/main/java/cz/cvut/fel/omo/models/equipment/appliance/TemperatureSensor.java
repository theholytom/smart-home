package cz.cvut.fel.omo.models.equipment.appliance;

import cz.cvut.fel.omo.models.events.Event;
import cz.cvut.fel.omo.models.interfaces.DeviceControlAPI;
import cz.cvut.fel.omo.models.interfaces.DeviceDataCollectionAPI;
import cz.cvut.fel.omo.models.interfaces.EventGenerator;

import java.util.List;

// ten by mohl byt nastaven aby sam generoval eventy, kdyz se zmeni teplota - na to by automaticky mel byt nastaveny
// aby se zmenila teplota v mistnosti, musi byt nejaky zdroj tepla, ktery se da zapnout a vypnout
// pripadne muzu pozadovat koupeni nejakeho zarizeni, ktere bude generovat teplo, kdyz teplota pod neco spadne
public class TemperatureSensor extends Appliance implements DeviceDataCollectionAPI, EventGenerator, DeviceControlAPI {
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
