package cz.cvut.fel.omo.models;

import cz.cvut.fel.omo.models.appliance.Appliance;
import cz.cvut.fel.omo.models.appliance.sensor.Sensor;
import cz.cvut.fel.omo.models.creatures.Animal;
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

    protected final String name;
    protected int temperature;
    protected int smokeLevel;
    protected int smellLevel;

    protected final List<Appliance> appliances;
    protected final List<Creature> creatures;
    protected final List<Sensor> sensors;

    public Area(String name) {
        this.name = name;
        this.appliances = new ArrayList<>();
        this.creatures = new ArrayList<>();
        this.sensors = new ArrayList<>();
        this.smellLevel = 0;
        this.temperature = 21;
        this.smokeLevel = 0;
    }

    public List<Person> getPeople() {
        return creatures.stream()
                .filter(c -> c instanceof Person)
                .map(c -> (Person) c)
                .collect(Collectors.toList());
    }

    public List<Animal> getAnimals() {
        return creatures.stream()
                .filter(c -> c instanceof Animal)
                .map(c -> (Animal) c)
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

    public void putAppliance(Appliance appliance) {
        appliances.add(appliance);
        System.out.println(appliance.getName() + " nastaveno " + name);
        appliance.setArea(this);
    }

    public void putCreature(Creature creature) {
        creatures.add(creature);
        System.out.println(creature.getName() + " is in " + name);
        creature.setArea(this);
    }
}
