package cz.cvut.fel.omo.models.appliance;

import cz.cvut.fel.omo.loggers.SimulationLogger;
import cz.cvut.fel.omo.models.enums.BlinderState;
import cz.cvut.fel.omo.models.events.Event;
import cz.cvut.fel.omo.models.interfaces.TimeSubscriber;
import cz.cvut.fel.omo.models.managers.TimeManager;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Blinders extends Appliance implements TimeSubscriber {

    private BlinderState blinderState;

    public Blinders() {
        super();
        this.blinderState = BlinderState.CLOSED;
        turnIdle();
        TimeManager.getInstance().subscribeToStrategyChange(this);
    }

    @Override
    public void handleEvent(Event event) {
//        switch (event.getType()) {
//            case LIGHT_OUTSIDE -> {
//                this.blinderState = BlinderState.OPENED;
//                System.out.println("Light automatically turned OFF");
//            }
//            case DARK_OUTSIDE -> {
//                this.blinderState = BlinderState.CLOSED;
//                System.out.println("Light automatically turned ON");
//            }
//        }
    }

    @Override
    public void update(int tick) {
        if (tick == TimeManager.getNIGHT_START()) {
            this.blinderState = BlinderState.CLOSED;
            System.out.println("Blinders automatically closed");
            SimulationLogger.getInstance().log("Blinders in " + this.area.getName() + " automatically closed");
        } else if (tick == TimeManager.getDAY_START()) {
            this.blinderState = BlinderState.OPENED;
            System.out.println("Blinders automatically opened");
            SimulationLogger.getInstance().log("Blinders in " + this.area.getName() + " automatically opened");
        }
    }
}
