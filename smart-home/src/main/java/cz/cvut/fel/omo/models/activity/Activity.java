package cz.cvut.fel.omo.models.activity;

import cz.cvut.fel.omo.models.enums.ActivityType;
import cz.cvut.fel.omo.models.events.Event;
import cz.cvut.fel.omo.models.others.SportEquipment;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Activity {
    private int leftTicks;
    private SportEquipment equipment;
    private ActivityType type;
    private Event parentEvent;

    public Activity(int leftTicks, SportEquipment equipment, ActivityType type) {
        this.leftTicks = leftTicks;
        this.equipment = equipment;
        this.type = type;
    }
}
