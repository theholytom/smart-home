package cz.cvut.fel.omo.patterns.factory;

import cz.cvut.fel.omo.util.CentralSystem;
import cz.cvut.fel.omo.models.TV;
import cz.cvut.fel.omo.models.Treadmill;
import cz.cvut.fel.omo.models.appliance.*;

public class ApplianceFactory {
    public static Fridge createFridge() {
        Fridge fridge = new Fridge();
        fridge.setElectricityConsumption(1);
        fridge.turnOn();
        fridge.setName("Fridge");
        System.out.println(fridge.getName() + " has been created");
        return fridge;
    }

    public static Toilet createToilet() {
        Toilet toilet = new Toilet();
        toilet.setElectricityConsumption(2);
        toilet.setWaterConsumption(1);
        toilet.turnOn();
        toilet.setName("Toilet");
        return toilet;
    }

    public static Mailbox createMailbox() {
        Mailbox mailbox = new Mailbox();
        mailbox.setElectricityConsumption(1);
        mailbox.turnOn();
        mailbox.setName("Mailbox");
        return mailbox;
    }

    public static Window createWindow() {
        Window window = new Window();
        window.setElectricityConsumption(1);
        window.turnOn();
        window.setName("Window");
        return window;
    }

    public static GamingStation createGamingStation() {
        GamingStation gamingStation = new GamingStation();
        gamingStation.setElectricityConsumption(3);
        gamingStation.setName("GamingStation");
        CentralSystem.getInstance().getUsableAppliances().add(gamingStation);
        return gamingStation;
    }

    public static Treadmill createTreadmill() {
        Treadmill treadmill = new Treadmill();
        treadmill.setElectricityConsumption(1);
        treadmill.setName("Treadmill");
        CentralSystem.getInstance().getUsableAppliances().add(treadmill);
        return treadmill;
    }

    public static TV createTV() {
        TV tv = new TV();
        tv.setElectricityConsumption(1);
        tv.setName("TV");
        CentralSystem.getInstance().getUsableAppliances().add(tv);
        return tv;
    }

    public static Appliance createAppliance(String type) {
        switch (type) {
            case "Fridge":
                return createFridge();
            case "Toilet":
                return createToilet();
            case "Mailbox":
                return createMailbox();
            case "Window":
                return createWindow();
            case "GamingStation":
                return createGamingStation();
            case "Heater":
                return createHeater();
            case "Light":
                createLight();
            default:
                return null;
        }
    }

    public static Heater createHeater() {
        Heater heater = new Heater();
        heater.setElectricityConsumption(3);
        heater.turnOn();
        heater.setName("Heater");
        return heater;
    }

    public static Light createLight() {
        Light light = new Light();
        light.setElectricityConsumption(2);
        light.turnOff();
        light.setName("Light");
        return light;
    }

    public static Blinders createBlinders(Window window) {
        Blinders blinders = new Blinders();
        window.setBlinders(blinders);
        blinders.setElectricityConsumption(0.5);
        blinders.turnOn();
        blinders.setName("Blinders");
        return blinders;
    }
}