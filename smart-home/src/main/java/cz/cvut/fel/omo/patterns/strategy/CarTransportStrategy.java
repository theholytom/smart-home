package cz.cvut.fel.omo.patterns.strategy;

import cz.cvut.fel.omo.util.CentralSystem;
import cz.cvut.fel.omo.models.others.Equipment;

// Concrete strategies
public class CarTransportStrategy implements ShoppingTransportStrategy {
    @Override
    public int getTicks() {
        return 3;
    }

    @Override
    public Equipment getVehicle() {
        return CentralSystem.getInstance()
                .getAvailableTransportEquipment()
                .stream()
                .filter(equipment -> equipment.getName().equals("CAR"))
                .findFirst()
                .orElse(null);
    }
}
