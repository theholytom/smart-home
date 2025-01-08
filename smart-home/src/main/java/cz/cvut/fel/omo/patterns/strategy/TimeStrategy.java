package cz.cvut.fel.omo.patterns.strategy;

public interface TimeStrategy {
    int getHungerIncrement();
    int getToiletIncrement();
    boolean shouldProcessEvents();
    String getTimePeriod();
}

