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
public class Room {
    private final String name;

    private int temperature;
    private int smokeLevel;
    private int smellLevel;

    private final List<Window> windows;
    private final List<Appliance> appliances;
    private final List<Creature> creatures;
    private final List<Sensor> sensors;

    public Room(String name, List<Window> windows) {
        this.name = name;
        this.windows = windows;
        this.appliances = new ArrayList<>();
        this.creatures = new ArrayList<>();
        this.sensors = new ArrayList<>();
        this.smellLevel = 0;
        this.temperature = 21;
    }

    public Room() {
        this.name = "Outside";
        this.windows = null;
        this.appliances = new ArrayList<>();
        this.creatures = new ArrayList<>();
        this.sensors = new ArrayList<>();
        this.smellLevel = 0;
        this.temperature = 20;
        this.smokeLevel = 0;
    };

    public List<Creature> getPeople() {
        return creatures.stream()
                .filter(c -> c instanceof Person)
                .collect(Collectors.toList());
    }

    public void tick() {
        tickSmellLevel();
        tickTemperature();
        notifySensors();
    }

    private void tickTemperature() {

        // check if all heaters in the room are on
        boolean heaterOn = appliances.stream()
                .filter(a -> a instanceof Heater)
                .map(a -> (Heater) a)
                .allMatch(heater -> heater.getState() instanceof OnState);

        if (heaterOn) {
            temperature++;
        } else {
            temperature--;
        }

        System.out.println("Temperature in " + name + " is " + temperature);
    }

    private void tickSmellLevel() {
        int previousSmellLevel = smellLevel;

        // Check for unflushed toilets
        boolean hasUnflushedToilet = appliances.stream()
                .filter(a -> a instanceof Toilet)
                .map(a -> (Toilet) a)
                .anyMatch(Toilet::isHasContent);

        // Update smell level
        if (hasUnflushedToilet) {
            smellLevel++;
        } else {
            smellLevel = 0;
        }

        // Only print if smell level changed
        if (previousSmellLevel != smellLevel) {
            System.out.println("Smell level in " + name + " is " + smellLevel);
        }
    }

    public void addSensor(Sensor sensor) {
        sensor.setRoom(this);
        sensors.add(sensor);
    }

    protected void notifySensors() {
        if (!sensors.isEmpty()) {
            sensors.forEach(Sensor::notifySensor);
        }
    }
}