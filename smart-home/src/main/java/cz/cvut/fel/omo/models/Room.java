package cz.cvut.fel.omo.models;

import cz.cvut.fel.omo.models.appliance.Appliance;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
public class Room {
    private final String name;

    private int temperature;

    private int lightIntensity;

    private final List<Door> doors;

    private final List<Window> windows;

    private final List<Appliance> appliances;

    public Room(String name, List<Door> doors, List<Window> windows, List<Appliance> appliances) {
        this.name = name;
        this.doors = doors;
        this.windows = windows;
        this.appliances = new ArrayList<>();
    }
}
