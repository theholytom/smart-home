package cz.cvut.fel.omo.models.equipment.appliance;

import cz.cvut.fel.omo.models.equipment.Equipment;

public abstract class Appliance extends Equipment {

    private int consumption;

    public Appliance() {
        super();
    }

    protected abstract void turnOn();
    protected abstract void turnOff();
}
