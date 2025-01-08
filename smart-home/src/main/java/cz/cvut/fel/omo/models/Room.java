package cz.cvut.fel.omo.models;

import cz.cvut.fel.omo.models.appliance.Appliance;
import cz.cvut.fel.omo.models.appliance.Heater;
import cz.cvut.fel.omo.models.appliance.Toilet;
import cz.cvut.fel.omo.models.appliance.sensor.Sensor;
import cz.cvut.fel.omo.models.appliance.sensor.SmellSensor;
import cz.cvut.fel.omo.models.appliance.state.OnState;
import cz.cvut.fel.omo.models.creatures.Creature;
import cz.cvut.fel.omo.models.creatures.Person;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Getter
@Setter
public class Room extends Area {

    private final List<Window> windows;

    public Room(String name, List<Window> windows) {
        super(name);
        this.windows = windows;
    }

    @Override
    public void tick() {
        tickSmellLevel();
        tickTemperature();
        notifySensors();
    }

    private void tickTemperature() {

        // check if all heaters in the room are on
        boolean heaterOn = getAppliances().stream()
                .filter(a -> a instanceof Heater)
                .map(a -> (Heater) a)
                .allMatch(heater -> heater.getState() instanceof OnState);

        if (heaterOn) {
            incrementTemperature();
        } else {
            decrementTemperature();
        }

        System.out.println("Temperature in " + getName() + " is " + getTemperature());
    }

    private void tickSmellLevel() {
        int previousSmellLevel = getSmellLevel();

        // Check for unflushed toilets
        boolean hasUnflushedToilet = getAppliances().stream()
                .filter(a -> a instanceof Toilet)
                .map(a -> (Toilet) a)
                .anyMatch(Toilet::isHasContent);

        // Update smell level
        if (hasUnflushedToilet) {
            incrementSmellLevel();
        } else {
            setSmellLevel(0);
        }
    }

    public String getSmellLevelString() {
        return switch (smellLevel) {
            case 0 -> name + ": No smell";
            case 1 -> name + ": Mild smell";
            case 2 -> name + ": Strong smell";
            default -> name + ": Unbearable smell";
        };
    }

    public void addSensor(Sensor sensor) {
        sensor.setRoom(this);
        sensors.add(sensor);
    }

    private void notifySensors() {
        if (!sensors.isEmpty()) {
            sensors.forEach(Sensor::notifySensor);
        }
    }
}