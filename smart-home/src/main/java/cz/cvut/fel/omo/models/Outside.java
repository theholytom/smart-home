package cz.cvut.fel.omo.models;

import cz.cvut.fel.omo.CentralSystem;
import cz.cvut.fel.omo.models.appliance.sensor.Sensor;
import lombok.Getter;

@Getter
public class Outside extends Room {

    private boolean sunUp;
    private boolean rain;

    private static Outside INSTANCE;

    private Outside() {
        super();
        this.sunUp = true;
        this.rain = false;
    }

    public static Outside getInstance() {
        if (INSTANCE == null) {
            INSTANCE = new Outside();
        }
        return INSTANCE;
    }

    @Override
    public void tick() {
        tickSun();
        tickRain();
    }

    private void tickSun() {
        int reducedTickNumber = CentralSystem.getInstance().getCurrentTick() % 24;

        // the sun is up if the time is between 6 and 21
        this.sunUp = reducedTickNumber > 5 && reducedTickNumber < 22;

        if (reducedTickNumber == 5) {
            System.out.println("The sun is up now");
        }
        if (reducedTickNumber == 22) {
            System.out.println("It is dark outside now");
        }
    }

    private void tickRain() {
    }


}
