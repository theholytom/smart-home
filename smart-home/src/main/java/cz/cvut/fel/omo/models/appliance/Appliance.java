package cz.cvut.fel.omo.models.appliance;

import cz.cvut.fel.omo.models.Area;
import cz.cvut.fel.omo.models.Room;
import cz.cvut.fel.omo.models.appliance.state.*;
import cz.cvut.fel.omo.models.events.Event;
import cz.cvut.fel.omo.models.interfaces.DeviceControlAPI;
import cz.cvut.fel.omo.models.interfaces.DeviceDataCollectionAPI;
import cz.cvut.fel.omo.models.interfaces.EventGenerator;
import cz.cvut.fel.omo.models.others.Documentation;
import cz.cvut.fel.omo.models.others.Equipment;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public abstract class Appliance implements DeviceControlAPI, DeviceDataCollectionAPI, EventGenerator {
    protected Area area;
    private Documentation documentation;
    private ApplianceState state;
    private int maxWearing;

    private double electricityConsumption;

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

        // if the max wearing is not 0 or lower -> repair the appliance and return true
        if (this.maxWearing > 0) {
            this.state = new OffState();
            return true;
        }

        // return false if the appliance cannot be saved
        System.out.println("He's done");
        return false;
    }


    public void wearDown() {

        // decrease the max wearing according to state
        this.maxWearing -= state.getWearing();

        // turn the appliance broken when worn down
        if (this.maxWearing <= 0) {
            this.state = new BrokenState();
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
