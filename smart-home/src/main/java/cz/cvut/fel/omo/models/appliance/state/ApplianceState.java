package cz.cvut.fel.omo.models.appliance.state;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
public abstract class ApplianceState {

    private double consumptionRatio;
    private int wearing;

}
