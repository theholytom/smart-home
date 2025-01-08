package cz.cvut.fel.omo.models.appliance.sensor;

import cz.cvut.fel.omo.CentralSystem;
import cz.cvut.fel.omo.models.appliance.Blinders;
import cz.cvut.fel.omo.models.House;
import cz.cvut.fel.omo.models.Outside;
import cz.cvut.fel.omo.models.Room;
import cz.cvut.fel.omo.models.appliance.Appliance;
import cz.cvut.fel.omo.models.appliance.Light;
import cz.cvut.fel.omo.models.appliance.state.OnState;
import cz.cvut.fel.omo.models.events.Event;

import java.util.List;

public class OutsideLightSensor extends Sensor {

    @Override
    public void generateEvents() {

    }

    @Override
    public void handleEvent(Event event) {

    }

    @Override
    public void notifySensor(Room room) {

    }

    @Override
    public void notifySensor() {
        // TODO misto toho aby si svetla odchytavaly eventy, tak je rozsvit pres observer patern

        /*boolean lightOutside = Outside.getInstance().isSunUp();
        List<Appliance> lights = House.getInstance().getAllAppliancesByType(Light.class);
        List<Appliance> blinders = House.getInstance().getAllAppliancesByType(Blinders.class);
        boolean lightsOn = lights.stream()
                .allMatch(light -> light.getState() instanceof OnState);

        Event.EventType eventType;
        if (lightOutside && lightsOn) {
            eventType = Event.EventType.LIGHT_OUTSIDE;
        } else if (!lightOutside && !lightsOn) {
            eventType = Event.EventType.DARK_OUTSIDE;
        } else {
            return;
        }

        // create event on each light in the house
        lights.forEach(appliance -> {
                    Event event = new Event(
                            eventType,
                            this,
                            appliance,
                            CentralSystem.getInstance().getCurrentTick(),
                            Event.Priority.LOW
                    );
                    CentralSystem.getInstance().getEventPool().addEvent(event);
                });

        // create event on every blinder in the house
        blinders.forEach(appliance -> {
            Event event = new Event(
                    eventType,
                    this,
                    appliance,
                    CentralSystem.getInstance().getCurrentTick(),
                    Event.Priority.LOW
            );
            CentralSystem.getInstance().getEventPool().addEvent(event);
        });

        System.out.println("Generating " + eventType + " event");*/
    }
}
