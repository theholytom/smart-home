package cz.cvut.fel.omo.models.appliance;

import cz.cvut.fel.omo.loggers.SimulationLogger;
import cz.cvut.fel.omo.models.events.Event;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


// japonska toaleta
@Getter
@Setter
@NoArgsConstructor
public class Toilet extends Appliance {
    private boolean isHeatedSeat;
    private boolean hasContent;

    @Override
    public void handleEvent(Event event) {
        if (event.getType() == Event.EventType.SMELL_DETECTED && hasContent) {
            flush();
            SimulationLogger.getInstance().log("Toilet automatically flushed due to smell detection");
        }
    }

    public void use() {
        setHasContent(true);
    }

    public void flush() {
        setHasContent(false);
    }
}
