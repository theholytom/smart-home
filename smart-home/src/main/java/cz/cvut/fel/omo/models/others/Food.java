package cz.cvut.fel.omo.models.others;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@AllArgsConstructor
@Getter
@Setter
public class Food {
    private String name;
    int quantity;
    private int expirationDate;
    private double state = 100;
}
