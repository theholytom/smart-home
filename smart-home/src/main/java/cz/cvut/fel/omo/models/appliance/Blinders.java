package cz.cvut.fel.omo.models;

import cz.cvut.fel.omo.models.appliance.Appliance;
import cz.cvut.fel.omo.models.appliance.state.IdleState;
import cz.cvut.fel.omo.models.enums.BlinderState;
import cz.cvut.fel.omo.models.events.Event;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Blinders extends Appliance {

    private BlinderState state;

    public Blinders() {
        this.state = BlinderState.OPENED;
        turnIdle();
    }

    @Override
    public void handleEvent(Event event) {
        switch (event.getType()) {
            case LIGHT_OUTSIDE -> {
                this.state = BlinderState.OPENED;
                System.out.println("Light automatically turned OFF");
            }
            case DARK_OUTSIDE -> {
                this.state = BlinderState.CLOSED;
                System.out.println("Light automatically turned ON");
            }
        }
    }
}
