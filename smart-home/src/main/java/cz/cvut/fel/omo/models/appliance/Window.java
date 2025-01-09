package cz.cvut.fel.omo.models.appliance;

import cz.cvut.fel.omo.models.events.Event;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@NoArgsConstructor
public class Window extends Appliance {

    @Setter
    private Blinders blinders;

    private boolean isOpen;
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
            }
            case Event.EventType.AIR_QUALITY_OK -> {
                close();
                System.out.println("Window closed after " + event.getType() + " event.");
            }
        }

    }
}
