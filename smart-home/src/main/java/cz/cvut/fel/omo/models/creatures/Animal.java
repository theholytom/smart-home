package cz.cvut.fel.omo.models.creatures;

import cz.cvut.fel.omo.models.enums.AnimalType;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class Animal extends Creature {

    private String name;

    private AnimalType type;
}
