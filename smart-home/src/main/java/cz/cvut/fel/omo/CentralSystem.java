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

@Getter
public class CentralSystem {

    /**
     * Event pool
     */
    private final EventCollection eventPool;

    /**
     * Singleton instance
     */
    private static CentralSystem instance;

    /**
     * Object pool for sport equipment
     */
    private final ObjectPool<SportEquipment> availableSportEquipment = new ObjectPool<>(SportEquipment.class, 0);

    /**
     * List for transport equipment
     */
    private final List<TransportEquipment> availableTransportEquipment = new ArrayList<>();

    /**
     * List for usable appliances
     */
    private final List<Appliance> usableAppliances = new ArrayList<>();

    public CentralSystem() {
        this.eventPool = new EventCollection();
    }

    /**
     * Singleton pattern
     * @return instance of CentralSystem
     */
    public static CentralSystem getInstance() {
       if (instance == null) {
           instance = new CentralSystem();
       }
       return instance;
    }
}
