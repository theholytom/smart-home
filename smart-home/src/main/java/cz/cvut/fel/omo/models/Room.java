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
    private int airQualityIndex; // from 0 - worst to 10 - best

    public Room(String name, List<Window> windows) {
        super(name);
        this.windows = windows;
        this.airQualityIndex = 10;
    }

    @Override
    public void tick() {
        tickSmellLevel();
        tickTemperature();
        tickAirQuality();
        notifySensors();
    }

    private void tickTemperature() {

        if (getTemperature() == 0) {
            return;
        }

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

    private void tickAirQuality() {
        int creatureCount = this.getCreatures().size();

        // decrease index according to the number of creatures in the room
        if (creatureCount == 0) {
            return;
        } else if (creatureCount <= 2) {
            this.airQualityIndex--;
        } else if (creatureCount <= 5) {
            this.airQualityIndex -= 2;
        } else {
            this.airQualityIndex -= 3;
        }

        // take a look if some window is open, if so, increase the index
        if (getWindows().stream().anyMatch(Window::isOpen)) {
            this.airQualityIndex += 3;
        }

        // keep the index in the boundaries
        if (airQualityIndex < 0) {
            this.airQualityIndex = 0;
        } else if (airQualityIndex > 10) {
            airQualityIndex = 10;
        }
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
}