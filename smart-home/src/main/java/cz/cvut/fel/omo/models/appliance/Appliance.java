package cz.cvut.fel.omo.models.appliance;

import cz.cvut.fel.omo.models.Room;
import cz.cvut.fel.omo.models.appliance.state.*;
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
    private ApplianceState state;
    private int maxWearing;

    @Override
    public void turnBroken() {
        this.state = new BrokenState();
    }

    @Override
    public void turnOn() {
        this.state = new OnState();
    }

    @Override
    public void turnOff() {
        this.state = new OffState();
    }

    @Override
    public void turnIdle() {
        this.state = new IdleState();
    }

    @Override
    public void repair() {
        this.state = new OffState();
    }
}
