package cz.cvut.fel.omo.models.equipment.appliance;

import cz.cvut.fel.omo.models.events.Event;
import cz.cvut.fel.omo.models.interfaces.DeviceControlAPI;
import cz.cvut.fel.omo.models.interfaces.DeviceDataCollectionAPI;
import cz.cvut.fel.omo.models.interfaces.EventGenerator;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

// japonska toaleta
@Getter
@Setter
@NoArgsConstructor
public class Toilet extends Appliance implements DeviceControlAPI, DeviceDataCollectionAPI, EventGenerator {
    private boolean isHeatedSeat;
    private boolean hasContent;

    // v případě, že je nespláchnuto příliš dlouho, zvedne se pachová úroveň
    // pokud je smellLevel příliš vysoký, je potřeba toaletu spláchnout
    // po spláchnutí se smellLevel bude lineárně snižovat
    // pokud je smellLevel 0, tak je toaleta čistá a člověk může jít na toaletu
    private int smellLevel;
    @Override
    public void turnOn() {
        setHeatedSeat(true);
    }

    @Override
    public void turnOff() {
        setHeatedSeat(false);
    }

    @Override
    public double getElectricityConsumption() {
        return 0;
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
    public List<Event> generateEvents() {
        return null;
    }

    public void flush() {
        setHasContent(false);
    }
}
