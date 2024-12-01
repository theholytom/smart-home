package cz.cvut.fel.omo.models;

import cz.cvut.fel.omo.models.creatures.Creature;
import cz.cvut.fel.omo.models.appliance.Appliance;
import cz.cvut.fel.omo.models.vehicles.Vehicle;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@AllArgsConstructor
@Getter
@Setter
public class Room {
    private final String name;

    private int temperature;

    private int lightIntensity;

    private final List<Creature> creatures;

    private final List<Door> doors;

    private final List<Window> windows;

    private final List<Appliance> appliances;

    private final List<Vehicle> vehicles;
}
