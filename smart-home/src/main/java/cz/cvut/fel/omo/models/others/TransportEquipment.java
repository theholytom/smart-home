package cz.cvut.fel.omo.models.others;

import cz.cvut.fel.omo.models.enums.TransportEquipmentType;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
public class TransportEquipment extends Equipment {
    private TransportEquipmentType type;

    @Override
    public String getName() {
        return type.name();
    }
}
