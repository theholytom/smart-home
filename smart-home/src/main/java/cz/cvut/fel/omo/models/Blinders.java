package cz.cvut.fel.omo.models;

import cz.cvut.fel.omo.models.enums.BlinderState;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Blinders {

    private BlinderState state;

    public Blinders() {
        this.state = BlinderState.CLOSED;
    }
}
