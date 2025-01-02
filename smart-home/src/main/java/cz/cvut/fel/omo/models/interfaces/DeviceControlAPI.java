package cz.cvut.fel.omo.models.interfaces;

public interface DeviceControlAPI {
    void turnOn();
    void turnOff();
    void turnIdle();
    boolean repair();
    void turnBroken();
}