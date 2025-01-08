package cz.cvut.fel.omo.models.activity;

import cz.cvut.fel.omo.models.enums.ActivityType;
import cz.cvut.fel.omo.models.events.Event;
import cz.cvut.fel.omo.models.others.Equipment;
import cz.cvut.fel.omo.models.others.SportEquipment;
import lombok.Getter;
import lombok.Setter;

import java.util.Optional;

@Getter
@Setter
public class Activity {
    private int leftTicks;
    private Equipment equipment;
    private ActivityType type;
    private Event parentEvent;

    public Activity(int leftTicks, Equipment equipment, ActivityType type) {
        this.leftTicks = leftTicks;
        this.equipment = equipment;
        this.type = type;
    }

    public Optional<Equipment> getEquipment() {
        return Optional.ofNullable(equipment);
    }
}
