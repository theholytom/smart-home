package cz.cvut.fel.omo.models.appliance;

import cz.cvut.fel.omo.models.Room;
import cz.cvut.fel.omo.models.events.Event;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;



@Getter
@Setter
@AllArgsConstructor
public class Heater extends Appliance {

    @Override
    public void handleEvent(Event event) {
        switch (event.getType()) {
            case HIGH_ROOM_TEMPERATURE -> {
                turnOff();
                System.out.println("Heater automatically turned OFF");
            }
            case LOW_ROOM_TEMPERATURE -> {
                turnOn();
                System.out.println("Heater automatically turned ON");
            }
        }
    }


}
