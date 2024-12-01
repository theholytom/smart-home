package cz.cvut.fel.omo.models.equipment.appliance;

import cz.cvut.fel.omo.models.Room;
import cz.cvut.fel.omo.models.equipment.Equipment;
import cz.cvut.fel.omo.models.others.Documentation;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public abstract class Appliance extends Equipment {
    private Room room;
    private Documentation documentation;
}
