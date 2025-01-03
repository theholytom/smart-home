package cz.cvut.fel.omo.models.appliance.sensor;

import cz.cvut.fel.omo.models.House;
import cz.cvut.fel.omo.models.events.Event;

public class SmellSensor extends Sensor {

    public SmellSensor() {
        this.setMaxLevel(8);
        this.setMinLevel(0);
    }

    @Override
    public void checkRoomLevel() {

        // if the room smell level exceeds the maximum level of the sensor and no smell violation was reported before -> generate new event
        if (this.getRoom().getSmellLevel() > this.getMaxLevel() && !this.isViolationReported()) {
            House.addEvent(new Event(Event.EventType.BAD_SMELL_DETECTED, this.getRoom(), null, null, Event.Priority.MEDIUM, 10));
            this.setViolationReported(true);
        }

        // if there is no bad smell anymore after violation was reported, reset violationReported to false
        if (this.getRoom().getSmellLevel() <= this.getMaxLevel() && this.isViolationReported()) {
            this.setViolationReported(false);
        }
    }
}
