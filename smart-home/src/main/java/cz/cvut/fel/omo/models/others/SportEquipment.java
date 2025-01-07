package cz.cvut.fel.omo.models.others;

import cz.cvut.fel.omo.models.enums.SportEquipmentType;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
@AllArgsConstructor
public class SportEquipment {
    private SportEquipmentType type;
}
