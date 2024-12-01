package cz.cvut.fel.omo.models.equipment.appliance;

import cz.cvut.fel.omo.models.Room;
import cz.cvut.fel.omo.models.events.Event;
import cz.cvut.fel.omo.models.interfaces.DeviceControlAPI;
import cz.cvut.fel.omo.models.interfaces.DeviceDataCollectionAPI;
import cz.cvut.fel.omo.models.interfaces.EventGenerator;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.List;


@Getter
@Setter
@AllArgsConstructor
public class Heater extends Appliance implements DeviceControlAPI, EventGenerator, DeviceDataCollectionAPI {
    private int wantedTemperature = 20;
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

    // TODO zjistim si teplotu v mistnosti a podle toho troski porostu
    public void increaseTemperature(Room room) {
        if (room.getTemperature() < wantedTemperature) {
            room.setTemperature(room.getTemperature() + 1);
        }
    }
}
