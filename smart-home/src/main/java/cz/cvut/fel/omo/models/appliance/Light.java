package cz.cvut.fel.omo.models.appliance;

import cz.cvut.fel.omo.models.events.Event;

public class Light extends Appliance {

    @Override
    public void handleEvent(Event event) {
        switch (event.getType()) {
            case LIGHT_OUTSIDE -> {
                this.turnOff();
                System.out.println("Light automatically turned OFF");
            }
            case DARK_OUTSIDE -> {
                this.turnOn();
                System.out.println("Light automatically turned ON");
            }
        }
    }
}
