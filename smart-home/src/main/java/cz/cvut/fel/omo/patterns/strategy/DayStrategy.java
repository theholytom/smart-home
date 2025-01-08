package cz.cvut.fel.omo.patterns.strategy;

public class DayStrategy implements TimeStrategy {
    @Override
    public int getHungerIncrement() {
        return 10; // Normal hunger increase during day
    }

    @Override
    public int getToiletIncrement() {
        return 5; // Normal toilet need increase during day
    }

    @Override
    public boolean shouldProcessEvents() {
        return true; // Process events during day
    }

    @Override
    public String getTimePeriod() {
        return "Day";
    }
}