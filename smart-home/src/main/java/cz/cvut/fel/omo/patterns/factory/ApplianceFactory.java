package cz.cvut.fel.omo.patterns.factory;

import cz.cvut.fel.omo.CentralSystem;
import cz.cvut.fel.omo.models.appliance.*;

public class ApplianceFactory {
    public static Fridge createFridge() {
        Fridge fridge = new Fridge();
        fridge.setElectricityConsumption(1);
        fridge.turnOn();
        return fridge;
    }

    public static Toilet createToilet() {
        Toilet toilet = new Toilet();
        toilet.setElectricityConsumption(2);
        toilet.turnOn();
        return toilet;
    }

    public static Mailbox createMailbox() {
        Mailbox mailbox = new Mailbox();
        mailbox.setElectricityConsumption(1);
        mailbox.turnOn();
        return mailbox;
    }

    public static Window createWindow() {
        Window window = new Window();
        window.setElectricityConsumption(1);
        window.turnOn();
        return window;
    }

    public static GamingStation createGamingStation() {
        GamingStation gamingStation = new GamingStation();
        gamingStation.setElectricityConsumption(3);
        gamingStation.turnIdle();
        gamingStation.turnOn();
        CentralSystem.getInstance().getUsableAppliances().add(gamingStation);
        return gamingStation;
    }

    public static Heater createHeater() {
        Heater heater = new Heater();
        heater.setElectricityConsumption(3);
        heater.turnOn();
        return heater;
    }
}