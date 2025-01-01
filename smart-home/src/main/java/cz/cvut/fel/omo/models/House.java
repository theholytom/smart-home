package cz.cvut.fel.omo.models;

import cz.cvut.fel.omo.models.events.Event;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

public class House {

    //Singleton
    private static House INSTANCE;

    @Setter
    @Getter
    private List<Floor> floors = new ArrayList<>();

    private List<Event> eventPool = new ArrayList<>();

    private House() {
    }

    public static House getInstance() {
        if (INSTANCE == null)
            INSTANCE = new House();
        return INSTANCE;
    }

    public static List<Event> getEventPool() {
        return INSTANCE.eventPool;
    }

    public static void addEvent(Event event) {
        INSTANCE.eventPool.add(event);
    }

    public void addFloor(Floor floor) {
        floors.add(floor);
    }

    public void removeFloor(Floor floor) {
        floors.remove(floor);
    }
}
