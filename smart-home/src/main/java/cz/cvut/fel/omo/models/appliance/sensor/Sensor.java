package cz.cvut.fel.omo.models.appliance.sensor;

import cz.cvut.fel.omo.models.appliance.Appliance;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter(AccessLevel.PROTECTED)
public abstract class Sensor extends Appliance {

    private int maxLevel;
    private int minLevel;

    private boolean violationReported;

    public abstract void checkRoomLevel();
}
