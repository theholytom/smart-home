package cz.cvut.fel.omo.models.appliance.sensor;

import cz.cvut.fel.omo.util.CentralSystem;
import cz.cvut.fel.omo.models.Room;
import cz.cvut.fel.omo.models.events.Event;
import cz.cvut.fel.omo.patterns.factory.EventFactory;

public class AirQualitySensor extends Sensor {

    public AirQualitySensor() {
        super();
        setMaxLevel(10);
        setMinLevel(3);
        setName("AirQualitySensor");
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

        Room room;
        if (this.area instanceof Room){
            room = (Room) this.area;
        } else {
            return;
        }

        int currentQualityIndex = room.getAirQualityIndex();

        if (isViolationReported() && currentQualityIndex >= getMinLevel() &&currentQualityIndex < getMaxLevel()) {
            setViolationReported(false);
            return;
        }

        if (!isViolationReported()) {

            if (currentQualityIndex >= getMaxLevel()) {
                room.getWindows().forEach(
                        window -> CentralSystem.getInstance()
                                .getEventPool()
                                .addEvent(
                                        EventFactory.getInstance()
                                                .createAirQualityOkEvent(this, window)
                                ));

                setViolationReported(true);
            } else if (currentQualityIndex <= getMinLevel()) {
                room.getWindows().forEach(
                        window -> CentralSystem.getInstance()
                                .getEventPool()
                                .addEvent(
                                        EventFactory.getInstance()
                                                .createLowAirQualityEvent(this, window)
                                ));
                setViolationReported(true);
            }
        }


    }
}
