package cz.cvut.fel.omo.models.vehicles;

import cz.cvut.fel.omo.models.enums.VehicleType;
import cz.cvut.fel.omo.models.interfaces.DeviceDataCollectionAPI;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class Vehicle {
    private VehicleType type;
}
