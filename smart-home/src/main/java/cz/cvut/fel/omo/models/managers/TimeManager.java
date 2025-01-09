package cz.cvut.fel.omo.models.managers;

import cz.cvut.fel.omo.models.appliance.Appliance;
import cz.cvut.fel.omo.models.appliance.Blinders;
import cz.cvut.fel.omo.models.appliance.Light;
import cz.cvut.fel.omo.patterns.strategy.DayStrategy;
import cz.cvut.fel.omo.patterns.strategy.NightStrategy;
import cz.cvut.fel.omo.patterns.strategy.TimeStrategy;
import lombok.Getter;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class TimeManager {
    private static TimeManager instance;
    private TimeStrategy currentStrategy;
    private int currentTick = 0;
    private static final int DAY_LENGTH = 24; //// Number of ticks in a full day
    @Getter
    private static final int NIGHT_START = 20; // Night starts at tick 20
    @Getter
    private static final int DAY_START = 6;// Day starts at tick 6
    @Getter
    private static final int[] LIGHT_UPDATE_TIME = {4, 7, 19, 23};
    private List<Blinders> strategyChangeSubscribers = new ArrayList<>();
    private List<Light> lightSubscribers = new ArrayList<>();

    private TimeManager() {
        currentStrategy = new DayStrategy();
    }

    public static TimeManager getInstance() {
        if (instance == null) {
            instance = new TimeManager();
        }
        return instance;
    }

    public void updateTime() {
        currentTick = (currentTick + 1) % DAY_LENGTH;
        updateStrategy();
        updateLights();
    }

    private void updateStrategy() {
        if (currentTick >= NIGHT_START || currentTick < DAY_START) {
            if (!(currentStrategy instanceof NightStrategy)) {
                currentStrategy = new NightStrategy();
                strategyChangeSubscribers.forEach(blinders -> blinders.update(NIGHT_START));
                System.out.println("Switching to night time");
            }
        } else {
            if (!(currentStrategy instanceof DayStrategy)) {
                currentStrategy = new DayStrategy();
                strategyChangeSubscribers.forEach(blinders -> blinders.update(DAY_START));
                System.out.println("Switching to day time");
            }
        }
    }

    private void updateLights() {
        if (Arrays.stream(LIGHT_UPDATE_TIME).anyMatch(time -> time == currentTick)) {
            lightSubscribers.forEach(light -> light.update(currentTick));
        }
    }

    public TimeStrategy getCurrentStrategy() {
        return currentStrategy;
    }

    public int getCurrentTick() {
        return currentTick;
    }

    public String getCurrentTime() {
        int hours = currentTick; // Each tick represents an hour
        int minutes = 0; // For now, each tick is a full hour, so minutes are 0

        // Ensure hours wrap around to match a 24-hour format
        String period = (hours >= 12) ? "PM" : "AM";
        hours = (hours % 12 == 0) ? 12 : hours % 12; // 0 and 12 are both 12 in 12-hour format

        return String.format("%d:%02d %s", hours, minutes, period);
    }

    public void subscribeToStrategyChange(Blinders blinders) {
        strategyChangeSubscribers.add(blinders);
    }

    public void lightSubscribe(Light light) {
        lightSubscribers.add(light);
    }
}
