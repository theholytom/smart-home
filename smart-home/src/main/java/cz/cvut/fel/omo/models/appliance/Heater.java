package cz.cvut.fel.omo.models.appliance;

import cz.cvut.fel.omo.loggers.SimulationLogger;
import cz.cvut.fel.omo.models.events.Event;


public class Heater extends Appliance {

    @Override
    public void handleEvent(Event event) {
        switch (event.getType()) {
            case HIGH_ROOM_TEMPERATURE -> {
                turnOff();
                System.out.println("Heater in " + this.area.getName() + " automatically turned OFF");
                SimulationLogger.getInstance().log("Heater in " + this.area.getName() + " automatically turned OFF");
            }
            case LOW_ROOM_TEMPERATURE -> {
                turnOn();
                System.out.println("Heater in " + this.area.getName() + " automatically turned ON");
                SimulationLogger.getInstance().log("Heater in " + this.area.getName() + " automatically turned ON");
            }
        }
    }


}
