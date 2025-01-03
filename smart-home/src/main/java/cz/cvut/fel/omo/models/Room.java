package cz.cvut.fel.omo.models;

import cz.cvut.fel.omo.models.appliance.Appliance;
import cz.cvut.fel.omo.models.creatures.Creature;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
public class Room {
    private final String name;

    private int temperature;

    // let's say 0 is the lowest and 10 the highest
    private int lightIntensity;
    private int smokeLevel;
    private int smellLevel;

    private final List<Door> doors;

    private final List<Window> windows;

    private List<Appliance> appliances;

    private List<Creature> creatures;

    public Room(String name, List<Door> doors, List<Window> windows) {
        this.name = name;
        this.doors = doors;
        this.windows = windows;
        this.appliances = new ArrayList<>();
        this.creatures = new ArrayList<>();
    }
}
