package cz.cvut.fel.omo.patterns.iterator;

import cz.cvut.fel.omo.models.events.Event;
import java.util.*;

public class EventCollection implements Iterable<Event> {
    private List<Event> events;

    public EventCollection() {
        this.events = new ArrayList<>();
    }

    public void addEvent(Event event) {
        // We check if there is alike event in the collection
        for (Event e : events) {
            if (e.equals(event)) {
                return;
            }
        }
        events.add(event);
    }

    public boolean contains(Event event) {
        for (Event e : events) {
            if (e.equals(event)) {
                return true;
            }
        }
        return false;
    }

    public List<Event> getAllEvents() {
        return events;
    }

    public void addEvents(Collection<Event> events) {
        this.events.addAll(events);
    }

    public Event getEvent(int index) {
        return events.get(index);
    }

    public void removeEvent(Event event) {
        events.remove(event);
    }

    public void deleteAllEventsByTypeAndTarget(Event.EventType type, Object target) {
        events.removeIf(event -> event.getType() == type && event.getTarget() == target);
    }

    @Override
    public Iterator<Event> iterator() {
        return new PriorityEventIterator(events);
    }

    private class PriorityEventIterator implements Iterator<Event> {
        private final List<Event> sortedEvents;
        private int currentIndex = 0;

        public PriorityEventIterator(List<Event> events) {
            this.sortedEvents = new ArrayList<>(events);
            sortedEvents.sort((e1, e2) -> e2.getPriority().compareTo(e1.getPriority()));
        }

        @Override
        public boolean hasNext() {
            return currentIndex < sortedEvents.size();
        }

        @Override
        public Event next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            return sortedEvents.get(currentIndex++);
        }
    }

    public List<Event> getActiveEvents() {
        return events.stream()
                .filter(Event::isActive)
                .toList();
    }
}