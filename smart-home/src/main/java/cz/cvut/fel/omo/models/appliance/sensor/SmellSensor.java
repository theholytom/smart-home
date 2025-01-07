package cz.cvut.fel.omo.models.appliance.sensor;

import cz.cvut.fel.omo.CentralSystem;
import cz.cvut.fel.omo.models.Room;
import cz.cvut.fel.omo.models.appliance.Toilet;
import cz.cvut.fel.omo.models.events.Event;

import java.awt.desktop.SystemSleepEvent;

public class SmellSensor extends Sensor {

    public SmellSensor() {
        this.setMaxLevel(2);
        this.setMinLevel(0);
    }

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
        int currentSmellLevel = this.room.getSmellLevel();
        if (currentSmellLevel < getMaxLevel()) {
            return;
        }

        System.out.println("Smell sensor in " + room.getName() + " is generating events");

        // Target is each not flushed toilet in the room
        room.getAppliances().stream()
                .filter(appliance -> appliance instanceof Toilet)
                .filter(appliance -> ((Toilet) appliance).isHasContent())
                .forEach(appliance -> {
                    Event event = new Event(
                            Event.EventType.SMELL_DETECTED,
                            this,
                            appliance,
                            null,
                            Event.Priority.LOW,
                            currentSmellLevel
                    );
                    CentralSystem.getInstance().getEventPool().addEvent(event);
                    System.out.println("Generating event for toilet in " + room.getName() + " with smell level: " + currentSmellLevel);
                });
    }
}
