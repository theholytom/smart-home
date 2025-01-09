package cz.cvut.fel.omo.models.appliance;

import cz.cvut.fel.omo.util.CentralSystem;
import cz.cvut.fel.omo.models.others.Statistics;
import cz.cvut.fel.omo.loggers.SimulationLogger;
import cz.cvut.fel.omo.models.Area;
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

import java.util.Random;

@Getter
@Setter
public abstract class Appliance extends Equipment implements DeviceControlAPI, DeviceDataCollectionAPI, EventGenerator {
    protected Area area;
    private Documentation documentation;
    private ApplianceState state;
    private int wear;

    private double electricityConsumption;
    private double gasConsumption;
    private double waterConsumption;

    private Statistics allTimeStatistics;

    public Appliance() {
        this.state = new OffState();
        allTimeStatistics = new Statistics();
        wear = 0;
    }

    @Override
    public void turnBroken() {
        this.state = new BrokenState();
    }

    @Override
    public void turnOn() {
        this.state = new OnState();
        allTimeStatistics.setUseCount(allTimeStatistics.getUseCount() + 1);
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
        Random rand = new Random();
        double chance = rand.nextDouble();

        if (chance < 0.5) {
            this.state = new OnState();
            this.wear = 0;
            this.documentation = new Documentation("Repair the freaking thing!");
            SimulationLogger.getInstance().log("Reading the documentation: " + documentation.getManual());
            SimulationLogger.getInstance().log("Appliance repair successful");
            return true;
        }
        else {

            // Make a buy a new one event
            Event event = EventFactory.getInstance().createBuyNewApplianceEvent(this);
            CentralSystem.getInstance().getEventPool().addEvent(event);
            SimulationLogger.getInstance().log("Appliance repair failed");
        }

        return false;
    }

    public void markStatistics() {
        allTimeStatistics.setElectricityConsumption(allTimeStatistics.getElectricityConsumption() + getElectricityConsumption());
        allTimeStatistics.setGasConsumption(allTimeStatistics.getGasConsumption() + getGasConsumption());
        allTimeStatistics.setWaterConsumption(allTimeStatistics.getWaterConsumption() + getWaterConsumption());
    }

    public void wearDown() {
        this.wear += state.getWearing();

        if (this.wear >= 100) {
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
        return gasConsumption * state.getConsumptionRatio();
    }

    @Override
    public double getWaterConsumption() {
        return waterConsumption * state.getConsumptionRatio();
    }

    @Override
    public void generateEvents() {
    }

    public abstract void handleEvent(Event event);

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

}
