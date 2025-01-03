package cz.cvut.fel.omo.models.appliance.sensor;

import cz.cvut.fel.omo.models.House;
import cz.cvut.fel.omo.models.events.Event;

public class SmokeSensor extends Sensor {

    public SmokeSensor() {
        this.setMaxLevel(5);
        this.setMinLevel(0);
    }

    @Override
    public void checkRoomLevel() {

        // if the room smoke level exceeds the maximum level of the sensor and no smoke violation was reported before -> generate new event
        if (this.getRoom().getSmokeLevel() > this.getMaxLevel() && !this.isViolationReported()) {
            House.addEvent(new Event(Event.EventType.SMOKE_DETECTED, this.getRoom(), null, null, Event.Priority.CRITICAL, 15));
            this.setViolationReported(true);
        }

        // if there is no smoke anymore after violation was reported, reset violationReported to false
        if (this.getRoom().getSmokeLevel() <= this.getMaxLevel() && this.isViolationReported()) {
            this.setViolationReported(false);
        }
    }
}
