package cz.cvut.fel.omo.patterns.strategy;

public class NightStrategy implements TimeStrategy {
    @Override
    public int getHungerIncrement() {
        return 5; // Lower hunger increase during night
    }

    @Override
    public int getToiletIncrement() {
        return 10; // Higher toilet need increase during night
    }

    @Override
    public boolean shouldProcessEvents() {
        return false; // Do not process events during night
    }

    @Override
    public String getTimePeriod() {
        return "Night";
    }
}
