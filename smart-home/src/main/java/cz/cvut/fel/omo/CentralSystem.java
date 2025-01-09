package cz.cvut.fel.omo;

import cz.cvut.fel.omo.models.appliance.Appliance;
import cz.cvut.fel.omo.models.others.SportEquipment;
import cz.cvut.fel.omo.models.others.TransportEquipment;
import cz.cvut.fel.omo.patterns.iterator.EventCollection;
import cz.cvut.fel.omo.patterns.objectpool.ObjectPool;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

public class CentralSystem {
    @Getter
    private EventCollection eventPool;

    private static CentralSystem instance;

    @Getter
    private ObjectPool<SportEquipment> availableSportEquipment = new ObjectPool<>(SportEquipment.class, 0);

    @Getter
    private List<TransportEquipment> availableTransportEquipment = new ArrayList<>();

    @Getter
    private List<Appliance> usableAppliances = new ArrayList<>();

    public CentralSystem() {
        this.eventPool = new EventCollection();
    }

    public static CentralSystem getInstance() {
       if (instance == null) {
           instance = new CentralSystem();
       }
       return instance;
    }
}
