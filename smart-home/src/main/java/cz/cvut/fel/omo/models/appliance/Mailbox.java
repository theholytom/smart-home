package cz.cvut.fel.omo.models.appliance;

import cz.cvut.fel.omo.CentralSystem;
import cz.cvut.fel.omo.loggers.SimulationLogger;
import cz.cvut.fel.omo.models.events.Event;
import cz.cvut.fel.omo.patterns.factory.EventFactory;

import java.util.Random;

public class Mailbox extends Appliance {

    private final Random rand = new Random();
    private boolean takeOver = true;

    @Override
    public void handleEvent(Event event) {

    }

    @Override
    public void generateEvents() {
        if (receiveMail()) {
            Event event = EventFactory.getInstance().createNewMailEvent(this);
            CentralSystem.getInstance().getEventPool().addEvent(event);
            SimulationLogger.getInstance().logEvent(event);
        }
    }

    private boolean receiveMail() {
        double random = rand.nextDouble();
        // only get new mail when the mailbox is empty
        if (random > 0.85 && takeOver) {
            takeOver = false;
            return true;
        }
        return false;
    }

    public void takeOverMail() {
        takeOver = true;
    }

}
