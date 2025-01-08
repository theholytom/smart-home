package cz.cvut.fel.omo.models.appliance.sensor;

import cz.cvut.fel.omo.models.Room;
import cz.cvut.fel.omo.models.appliance.Appliance;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter(AccessLevel.PROTECTED)
@NoArgsConstructor
public abstract class Sensor extends Appliance {

    private int maxLevel;
    private int minLevel;

    private boolean violationReported;

    public abstract void generateEvents();

    public abstract void notifySensor(Room room);

    public abstract void notifySensor();
}
