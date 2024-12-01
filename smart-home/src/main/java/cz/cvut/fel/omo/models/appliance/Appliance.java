package cz.cvut.fel.omo.models.appliance;

import cz.cvut.fel.omo.models.Room;
import cz.cvut.fel.omo.models.interfaces.DeviceControlAPI;
import cz.cvut.fel.omo.models.interfaces.DeviceDataCollectionAPI;
import cz.cvut.fel.omo.models.interfaces.EventGenerator;
import cz.cvut.fel.omo.models.others.Documentation;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public abstract class Appliance implements DeviceControlAPI, DeviceDataCollectionAPI, EventGenerator {
    private Room room;
    private Documentation documentation;
}
