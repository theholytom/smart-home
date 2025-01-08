package cz.cvut.fel.omo.models.appliance;

import cz.cvut.fel.omo.models.enums.BlinderState;
import cz.cvut.fel.omo.models.events.Event;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Blinders extends Appliance {

    private BlinderState blinderState;

    public Blinders() {
        this.blinderState = BlinderState.OPENED;
        turnIdle();
    }

    @Override
    public void handleEvent(Event event) {
        switch (event.getType()) {
            case LIGHT_OUTSIDE -> {
                this.blinderState = BlinderState.OPENED;
                System.out.println("Light automatically turned OFF");
            }
            case DARK_OUTSIDE -> {
                this.blinderState = BlinderState.CLOSED;
                System.out.println("Light automatically turned ON");
            }
        }
    }
}
