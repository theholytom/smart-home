package cz.cvut.fel.omo.models.appliance;

import cz.cvut.fel.omo.loggers.SimulationLogger;
import cz.cvut.fel.omo.models.events.Event;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
public class Window extends Appliance {

    @Setter
    private Blinders blinders;

    private boolean isOpen;

    public Window() {
        this.isOpen = false;
    }

    private void open() {
        isOpen = true;
    }
    private void close() {
        isOpen = false;
    }

    @Override
    public void handleEvent(Event event) {
        switch (event.getType()) {
            case Event.EventType.LOW_AIR_QUALITY -> {
                open();
                System.out.println("Window opened after " + event.getType() + " event.");
                event.setTarget(this);
                SimulationLogger.getInstance().log("Window in " + this.area.getName() + " opened after " + event.getType() + " event.");
            }
            case Event.EventType.AIR_QUALITY_OK -> {
                close();
                System.out.println("Window closed after " + event.getType() + " event.");
                event.setTarget(this);
                SimulationLogger.getInstance().log("Window in " + this.area.getName() + " closed after " + event.getType() + " event.");
            }
        }

    }
}
