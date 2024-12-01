package cz.cvut.fel.omo.models.creatures;

import cz.cvut.fel.omo.models.enums.PersonType;
import cz.cvut.fel.omo.models.events.Event;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class Person extends Creature {

    private String firstName;

    private String lastName;

    private PersonType type;
}
