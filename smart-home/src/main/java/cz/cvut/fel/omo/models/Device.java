package cz.cvut.fel.omo.models;

public abstract class Device extends Equipment {
    public Device() {
        super();
    }
    protected abstract void turnOn();
    protected abstract void turnOff();
}
