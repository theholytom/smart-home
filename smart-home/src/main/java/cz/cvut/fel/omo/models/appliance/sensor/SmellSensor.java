package cz.cvut.fel.omo.models.appliance.sensor;

import cz.cvut.fel.omo.util.CentralSystem;
import cz.cvut.fel.omo.models.Room;
import cz.cvut.fel.omo.models.appliance.Toilet;
import cz.cvut.fel.omo.models.events.Event;
import cz.cvut.fel.omo.models.managers.TimeManager;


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
        int currentSmellLevel = this.area.getSmellLevel();
        if (currentSmellLevel < getMaxLevel()) {
            return;
        }

        System.out.println("Smell sensor in " + area.getName() + " is generating events");

        // Target is each not flushed toilet in the room
        area.getAppliances().stream()
                .filter(appliance -> appliance instanceof Toilet)
                .filter(appliance -> ((Toilet) appliance).isHasContent())
                .forEach(appliance -> {
                    Event event = new Event(
                            Event.EventType.SMELL_DETECTED,
                            this,
                            appliance,
                            TimeManager.getInstance().getCurrentTick(),
                            Event.Priority.LOW,
                            Event.EventTargetType.APPLIANCE
                    );
                    CentralSystem.getInstance().getEventPool().addEvent(event);
                    System.out.println("Generating event for toilet in " + area.getName() + " with smell level: " + currentSmellLevel);
                });
    }
}
