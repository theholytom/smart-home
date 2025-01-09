package cz.cvut.fel.omo.patterns.template;

import cz.cvut.fel.omo.CentralSystem;
import cz.cvut.fel.omo.models.Floor;
import cz.cvut.fel.omo.models.House;
import cz.cvut.fel.omo.models.Room;
import cz.cvut.fel.omo.models.appliance.Heater;
import cz.cvut.fel.omo.models.appliance.Window;
import cz.cvut.fel.omo.models.appliance.sensor.AirQualitySensor;
import cz.cvut.fel.omo.models.appliance.sensor.TemperatureSensor;
import cz.cvut.fel.omo.patterns.factory.ApplianceFactory;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public abstract class ConfigurationTemplate {
    protected House house = House.getInstance();
    protected CentralSystem centralSystem = CentralSystem.getInstance();

    public final void configure() {
        configureFloors();
        configureRooms();
        configureAppliances();
        configureSensors();
        configureCreatures();
        configureEquipment();
    }

    protected abstract List<Floor> configureFloors();
    protected abstract Map<Floor, List<Room>> configureRooms();
    protected abstract void configureAppliances();
    protected abstract void configureCreatures();
    protected abstract void configureEquipment();
    protected abstract void configureSensors();

    protected Room createRoom(String name) {
        Room room = new Room(name, new ArrayList<>());
        room.addSensor(new TemperatureSensor(10, 30));
        room.putAppliance(ApplianceFactory.createHeater());
        room.putAppliance(ApplianceFactory.createLight());
        Window window = ApplianceFactory.createWindow();
        room.putWindow(window);
        room.putAppliance(ApplianceFactory.createBlinders(window));
        room.addSensor(new AirQualitySensor());
        return room;
    }
}
