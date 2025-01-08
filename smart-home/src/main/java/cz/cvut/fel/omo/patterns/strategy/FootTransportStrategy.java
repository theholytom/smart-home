package cz.cvut.fel.omo.patterns.strategy;

import cz.cvut.fel.omo.models.others.Equipment;

public class FootTransportStrategy implements ShoppingTransportStrategy {
    @Override
    public int getTicks() {
        return 10;
    }

    @Override
    public Equipment getVehicle() {
        return null;
    }
}
