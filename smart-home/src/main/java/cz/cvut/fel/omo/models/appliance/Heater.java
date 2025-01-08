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

    }


}
