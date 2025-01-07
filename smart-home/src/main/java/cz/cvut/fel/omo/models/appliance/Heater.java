package cz.cvut.fel.omo.models.appliance;

import cz.cvut.fel.omo.models.Room;
import cz.cvut.fel.omo.models.events.Event;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.List;


@Getter
@Setter
@AllArgsConstructor
public class Heater extends Appliance {
    private int wantedTemperature = 20;
    @Override
    public void turnOn() {

    }

    @Override
    public void turnOff() {

    }

    @Override
    public void generateEvents() {
        return;
    }

    @Override
    public void handleEvent(Event event) {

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
