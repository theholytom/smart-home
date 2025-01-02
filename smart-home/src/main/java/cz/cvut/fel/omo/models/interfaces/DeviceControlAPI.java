package cz.cvut.fel.omo.models.interfaces;

public interface DeviceControlAPI {
    void turnOn();
    void turnOff();
    void turnIdle();
    void repair();
    void turnBroken();
}