package cz.cvut.fel.omo.models;

import cz.cvut.fel.omo.models.appliance.Appliance;
import cz.cvut.fel.omo.models.appliance.sensor.Sensor;
import cz.cvut.fel.omo.models.creatures.Creature;
import cz.cvut.fel.omo.models.creatures.Person;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Getter
@Setter
public abstract class Area {

    private final String name;
    private int temperature;
    private int smokeLevel;
    private int smellLevel;

    private final List<Appliance> appliances;
    private final List<Creature> creatures;
    private final List<Sensor> sensors;

    public Area() {
        this.name = "Outside";
        this.appliances = new ArrayList<>();
        this.creatures = new ArrayList<>();
        this.sensors = new ArrayList<>();
        this.smellLevel = 0;
        this.temperature = 21;
        this.smokeLevel = 0;
    }

    public Area(String name) {
        this.name = name;
        this.appliances = new ArrayList<>();
        this.creatures = new ArrayList<>();
        this.sensors = new ArrayList<>();
        this.smellLevel = 0;
        this.temperature = 21;
        this.smokeLevel = 0;
    }

    public List<Creature> getPeople() {
        return creatures.stream()
                .filter(c -> c instanceof Person)
                .collect(Collectors.toList());
    }

    public abstract void tick();

    public void addSensor(Sensor sensor) {
        sensor.setArea(this);
        sensors.add(sensor);
    }

    protected void notifySensors() {
        if (!sensors.isEmpty()) {
            sensors.forEach(Sensor::notifySensor);
        }
    }

    public void incrementTemperature() {
        temperature++;
    }

    public void decrementTemperature() {
        temperature--;
    }

    public void incrementSmellLevel() {
        smellLevel++;
    }
}
