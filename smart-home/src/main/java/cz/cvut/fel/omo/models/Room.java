package cz.cvut.fel.omo.models;

import cz.cvut.fel.omo.models.creatures.Creature;
import cz.cvut.fel.omo.models.equipment.appliance.Appliance;
import lombok.Getter;

import java.util.List;

public class Room {
    @Getter
    private final String name;

    private int temperature;

    private int wantedTemperature;

    private int deltaOfTemperature;

    @Getter
    private final List<Creature> creatures;

    @Getter
    private final List<Door> doors;

    @Getter
    private final List<Window> windows;

    @Getter
    private final List<Appliance> appliances;
}
