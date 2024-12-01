package cz.cvut.fel.omo.models.interfaces;

import cz.cvut.fel.omo.models.events.Event;

import java.util.List;

public interface EventGenerator {
    List<Event> generateEvents();
}
