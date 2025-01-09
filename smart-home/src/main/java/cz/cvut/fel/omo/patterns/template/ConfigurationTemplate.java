package cz.cvut.fel.omo.patterns.template;

import cz.cvut.fel.omo.CentralSystem;
import cz.cvut.fel.omo.models.Floor;
import cz.cvut.fel.omo.models.House;
import cz.cvut.fel.omo.models.Room;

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
}
