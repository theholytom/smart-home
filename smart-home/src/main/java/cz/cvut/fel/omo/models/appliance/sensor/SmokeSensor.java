package cz.cvut.fel.omo.models.appliance.sensor;

import cz.cvut.fel.omo.util.CentralSystem;
import cz.cvut.fel.omo.models.Room;
import cz.cvut.fel.omo.models.events.Event;
import cz.cvut.fel.omo.models.managers.TimeManager;

public class SmokeSensor extends Sensor {

    public SmokeSensor() {
        this.setMaxLevel(5);
        this.setMinLevel(0);
    }

    @Override
    public void generateEvents() {

        // if the room smoke level exceeds the maximum level of the sensor and no smoke violation was reported before -> generate new event
        if (this.getArea().getSmokeLevel() > this.getMaxLevel() && !this.isViolationReported()) {
            CentralSystem.getInstance().getEventPool().addEvent(new Event(Event.EventType.SMOKE_DETECTED, this.getArea(), null, TimeManager.getInstance().getCurrentTick(), Event.Priority.CRITICAL, Event.EventTargetType.APPLIANCE));
            this.setViolationReported(true);
        }

        // if there is no smoke anymore after violation was reported, reset violationReported to false
        if (this.getArea().getSmokeLevel() <= this.getMaxLevel() && this.isViolationReported()) {
            this.setViolationReported(false);
        }
    }

    @Override
    public void handleEvent(Event event) {

    }

    @Override
    public void notifySensor(Room room) {
    }

    @Override
    public void notifySensor() {

    }
}
