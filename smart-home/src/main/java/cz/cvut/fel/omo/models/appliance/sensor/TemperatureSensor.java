package cz.cvut.fel.omo.models.appliance.sensor;

import cz.cvut.fel.omo.CentralSystem;
import cz.cvut.fel.omo.models.House;
import cz.cvut.fel.omo.models.Room;
import cz.cvut.fel.omo.models.appliance.Heater;
import cz.cvut.fel.omo.models.appliance.Toilet;
import cz.cvut.fel.omo.models.events.Event;
import cz.cvut.fel.omo.models.managers.TimeManager;

// ten by mohl byt nastaven aby sam generoval eventy, kdyz se zmeni teplota - na to by automaticky mel byt nastaveny
// aby se zmenila teplota v mistnosti, musi byt nejaky zdroj tepla, ktery se da zapnout a vypnout
// pripadne muzu pozadovat koupeni nejakeho zarizeni, ktere bude generovat teplo, kdyz teplota pod neco spadne
public class TemperatureSensor extends Sensor {

    /**
     * Constructor sets the lower number as minimum and the higher as maximum
     */
    public TemperatureSensor(int temp1, int temp2) {
        this.setMinLevel(Math.min(temp1, temp2));
        this.setMaxLevel(Math.max(temp1, temp2));
    }

    /**
     * Method checks if the room temperature is between the preset boundaries.
     * If not and there was no event created before, it creates new event.
     */
    @Override
    public void generateEvents() {
        int roomTemp = this.getArea().getTemperature();

        /*// if the room temperature exceeds the maximum level of the sensor and no violation was reported before -> generate new event
        if (roomTemp > this.getMaxLevel() && !this.isViolationReported()) {
            CentralSystem.addEvent(new Event(Event.EventType.HIGH_ROOM_TEMPERATURE, this.getRoom(), null, null, Event.Priority.MEDIUM, 10));
            this.setViolationReported(true);
        }

        // if the room temperature does not exceed the minimum level of the sensor and no violation was reported before -> generate new event
        if (roomTemp < this.getMinLevel() && !this.isViolationReported()) {
            House.addEvent(new Event(Event.EventType.LOW_ROOM_TEMPERATURE, this.getRoom(), null, null, Event.Priority.MEDIUM, 10));
            this.setViolationReported(true);
        }

        // reset the boolean if there is no problem
        if (roomTemp <= this.getMaxLevel() && roomTemp >= this.getMinLevel() && this.isViolationReported()) {
            this.setViolationReported(false);
        }*/

    }

    @Override
    public void handleEvent(Event event) {

    }

    @Override
    public void notifySensor(Room room) {

    }

    @Override
    public void notifySensor() {
        int roomTemp = this.getArea().getTemperature();

        if (roomTemp <= getMaxLevel() && roomTemp >= getMinLevel()) {
            return;
        }

        System.out.println("Temperature sensor in " + area.getName() + " is generating events");

        // choose correct eventType according to the temperature
        Event.EventType eventType;
        if (roomTemp < getMinLevel()) {
            eventType = Event.EventType.LOW_ROOM_TEMPERATURE;

        } else if (roomTemp > getMaxLevel()) {
            eventType = Event.EventType.HIGH_ROOM_TEMPERATURE;
        } else {
            return;
        }

        // create event on each heater in the room
        area.getAppliances().stream()
                .filter(appliance -> appliance instanceof Heater)
                .forEach(appliance -> {
                    Event event = new Event(
                            eventType,
                            this,
                            appliance,
                            TimeManager.getInstance().getCurrentTick(),
                            Event.Priority.LOW,
                            Event.EventTargetType.APPLIANCE
                    );
                    CentralSystem.getInstance().getEventPool().addEvent(event);
                });

        System.out.println("Generating " + eventType + " event in " + area.getName() + " with temperature: " + roomTemp);
    }
}
