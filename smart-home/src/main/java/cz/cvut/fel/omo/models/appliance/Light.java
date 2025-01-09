package cz.cvut.fel.omo.models.appliance;

import cz.cvut.fel.omo.loggers.SimulationLogger;
import cz.cvut.fel.omo.models.events.Event;
import cz.cvut.fel.omo.models.interfaces.TimeSubscriber;
import cz.cvut.fel.omo.models.managers.TimeManager;

import java.util.Arrays;

public class Light extends Appliance implements TimeSubscriber {

    private final int[] updateTimes;

    public Light() {
        super();
        this.updateTimes = TimeManager.getLIGHT_UPDATE_TIME();
        Arrays.sort(updateTimes);
        TimeManager.getInstance().lightSubscribe(this);
    }

    @Override
    public void handleEvent(Event event) {
        switch (event.getType()) {
            case LIGHT_OUTSIDE -> {
                this.turnOff();
                System.out.println("Light automatically turned OFF");
            }
            case DARK_OUTSIDE -> {
                this.turnOn();
                System.out.println("Light automatically turned ON");
            }
        }
    }

    @Override
    public void update(int tick) {
        if (tick == updateTimes[0] || tick == updateTimes[2]) {
            this.turnOn();
            System.out.println("Light automatically turned ON");
            SimulationLogger.getInstance().log("Light in " + this.area.getName() + " automatically turned ON");
        } else if (tick == updateTimes[1] || tick == updateTimes[3]) {
            this.turnOff();
            System.out.println("Light automatically turned OFF");
            SimulationLogger.getInstance().log("Light in " + this.area.getName() + " automatically turned OFF");
        }
    }
}
