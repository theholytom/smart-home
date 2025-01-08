package cz.cvut.fel.omo.patterns.strategy;

import cz.cvut.fel.omo.models.others.Equipment;

public interface ShoppingTransportStrategy {
    int getTicks();

    Equipment getVehicle();
}
