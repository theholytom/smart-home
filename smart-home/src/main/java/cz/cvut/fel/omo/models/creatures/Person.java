package cz.cvut.fel.omo.models.creatures;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Person extends Creature {

    private String firstName;

    private String lastName;

    private PersonType type;

    public Person(String firstName, String lastName, int age) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.setAge(age);
    }
}
