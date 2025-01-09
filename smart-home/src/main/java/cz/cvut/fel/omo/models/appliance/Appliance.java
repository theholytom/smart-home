package cz.cvut.fel.omo.models.appliance;

import cz.cvut.fel.omo.CentralSystem;
import cz.cvut.fel.omo.models.Area;
import cz.cvut.fel.omo.models.Room;
import cz.cvut.fel.omo.models.appliance.state.*;
import cz.cvut.fel.omo.models.events.Event;
import cz.cvut.fel.omo.models.interfaces.DeviceControlAPI;
import cz.cvut.fel.omo.models.interfaces.DeviceDataCollectionAPI;
import cz.cvut.fel.omo.models.interfaces.EventGenerator;
import cz.cvut.fel.omo.models.others.Documentation;
import cz.cvut.fel.omo.models.others.Equipment;
import cz.cvut.fel.omo.patterns.factory.EventFactory;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public abstract class Appliance extends Equipment implements DeviceControlAPI, DeviceDataCollectionAPI, EventGenerator {
    protected Area area;
    private Documentation documentation;
    private ApplianceState state;
    private int maxWearing;

    private double electricityConsumption;

    public Appliance() {
        this.state = new OffState();
        maxWearing = 100;
    }

    @Override
    public void turnBroken() {
        this.state = new BrokenState();
    }

    @Override
    public void turnOn() {
        this.state = new OnState();
    }

    @Override
    public void turnOff() {
        this.state = new OffState();
    }

    @Override
    public void turnIdle() {
        this.state = new IdleState();
    }

    @Override
    public boolean repair() {
        if (this.maxWearing > 0) {
            this.state = new OffState();
            return true;
        }

        System.out.println(getName() + " is done");
        return false;
    }

    public void wearDown() {
        this.maxWearing -= state.getWearing();

        if (this.maxWearing <= 0) {
            this.state = new BrokenState();

            // Make a fix event
            Event event = EventFactory.getInstance().createBrokenApplianceEvent(this);
            CentralSystem.getInstance().getEventPool().addEvent(event);
        }
    }

    @Override
    public double getElectricityConsumption() {
        return electricityConsumption * state.getConsumptionRatio();
    }

    @Override
    public double getGasConsumption() {
        return 0;
    }

    @Override
    public double getWaterConsumption() {
        return 0;
    }

    @Override
    public double getFunctionality() {
        return 0;
    }

    @Override
    public void generateEvents() {
    }

    public abstract void handleEvent(Event event);

    @Override
    public String getName() {
        return "some appliance";
    }

}
