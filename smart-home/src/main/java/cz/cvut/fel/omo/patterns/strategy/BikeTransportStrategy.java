package cz.cvut.fel.omo.patterns.strategy;

import cz.cvut.fel.omo.CentralSystem;
import cz.cvut.fel.omo.models.enums.TransportEquipmentType;
import cz.cvut.fel.omo.models.enums.VehicleType;
import cz.cvut.fel.omo.models.others.Equipment;

public class BikeTransportStrategy implements ShoppingTransportStrategy {
    @Override
    public int getTicks() {
        return 5;
    }

    @Override
    public Equipment getVehicle() {
        return CentralSystem.getInstance()
                .getAvailableTransportEquipment()
                .stream()
                .filter(equipment -> equipment.getName().equals(TransportEquipmentType.BIKE.name()))
                .findFirst()
                .orElse(null);
    }


}
