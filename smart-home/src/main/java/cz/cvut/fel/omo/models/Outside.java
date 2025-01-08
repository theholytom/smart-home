package cz.cvut.fel.omo.models;

import cz.cvut.fel.omo.CentralSystem;
import cz.cvut.fel.omo.models.appliance.sensor.Sensor;
import lombok.Getter;

@Getter
public class Outside extends Area {
    private static Outside INSTANCE;

    private Outside() {
        super("Outside");
    }

    public static Outside getInstance() {
        if (INSTANCE == null) {
            INSTANCE = new Outside();
        }
        return INSTANCE;
    }

    @Override
    public void tick() {
        notifySensors();
    }
}
