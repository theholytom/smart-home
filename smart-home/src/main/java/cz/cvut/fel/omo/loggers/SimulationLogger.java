package cz.cvut.fel.omo.loggers;

import cz.cvut.fel.omo.models.House;
import cz.cvut.fel.omo.models.appliance.Appliance;
import cz.cvut.fel.omo.models.creatures.Creature;
import cz.cvut.fel.omo.models.events.Event;
import cz.cvut.fel.omo.models.managers.TimeManager;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class SimulationLogger {
    private static SimulationLogger instance;
    private static final String LOG_FILE = "simulation_log.txt";
    private static final String EVENT_LOG_FILE = "event_log_file.txt";
    private PrintWriter writer;
    private PrintWriter eventWriter;
    private int currentTick = 0;

    SimulationLogger() {
        try {
            writer = new PrintWriter(new FileWriter(LOG_FILE));
            eventWriter = new PrintWriter(new FileWriter(EVENT_LOG_FILE));
        } catch (IOException e) {
            System.err.println("Failed to create log file: " + e.getMessage());
        }
    }

    SimulationLogger(String filename) {
        try {
            writer = new PrintWriter(new FileWriter(filename));
        } catch (IOException e) {
            System.err.println("Failed to create log file: " + e.getMessage());
        }
    }

    public static SimulationLogger getInstance() {
        if (instance == null) {
            instance = new SimulationLogger();
        }
        return instance;
    }

    public void startNewTick(int tick) {
        currentTick = tick;
        logClean("=================================");
        log("Tick: " + tick);
        logClean("=================================");
    }

    public void logTime(String timePeriod) {
        log("\nTime Period: " + timePeriod);
    }

    public void logRoomState(String roomName, double temperature, String smellLevel, int airQuality) {
        logClean("\nRoom: " + roomName.toUpperCase());
        logClean("Temperature: " + temperature);
        logClean("Smell Level: " + smellLevel);
        logClean("Air Quality Index: " + airQuality);
    }

    public void logCreatureLocation(String creatureName, String roomName) {
        logClean(creatureName + " is in " + roomName);
    }

    public void logEvent(Event event) {
        String nameOfSource;
        if (event.getSource() instanceof Creature) {
            nameOfSource = ((Creature) event.getSource()).getName();
        }
        else if (event.getSource() instanceof Appliance) {
            nameOfSource = ((Appliance) event.getSource()).getName();
        }
        else {
            nameOfSource = "unknown";
        }

        String eventType = event.getType().toString();
        String message = "EVENT: " + nameOfSource + " -> " + eventType;

        log(message);
        logToEvent(message);
    }

    public void logEventHandle(Event event) {
        String eventType = event.getType().toString();

        String target;
        if (event.getTarget() instanceof Creature) {
            target = ((Creature) event.getTarget()).getName();
        }
        else {
            target = event.getTarget().toString();
        }

        String m = "EVENT HANDLE: " + eventType + " handled by " + target;
        log(m);
        logToEvent(m);
    }

    public void logCreatureState(String creatureName, double hunger, double toiletNeed) {
        log("\nCreature State - " + creatureName + ":");
        log("Hunger: " + String.format("%.1f%%", hunger));
        log("Toilet Need: " + String.format("%.1f%%", toiletNeed));
    }

    public void logApplianceState(String applianceName, double wear) {
        logClean("\nAppliance State - " + applianceName + ":");
        logClean("Wear Level: " + String.format("%.1f%%", wear));
    }

    public void logAvailableEquipment(String type, String equipment) {
        log("\nAvailable " + type + ": " + equipment);
    }

    public void log(String message) {
        String timestamp = TimeManager.getInstance().getCurrentTime();
        writer.println("[Tick " + currentTick + " | " + timestamp + "] " + message);
        writer.flush();
    }

    private void logClean(String message) {
        writer.println(message);
        writer.flush();
    }

    public void logToEvent(String message) {
        String timestamp = TimeManager.getInstance().getCurrentTime();
        eventWriter.println("[Tick " + currentTick + " | " + timestamp + "] " + message);
        eventWriter.flush();
    }

    public void logHouseStatus() {
        House house = House.getInstance();
        System.out.println("\nCurrent house status:");

        house.getRooms().forEach(room -> {
            logRoomState(room.getName(), room.getTemperature(), room.getSmellLevelString(), room.getAirQualityIndex());
            room.getPeople().forEach(person -> {
                logCreatureLocation(person.getName(), room.getName());
            });
        });
    }

    public void logCurrentApplianceStatus() {
        House house = House.getInstance();
        System.out.println("\nCurrent appliance status:");

        house.getEveryAppliance().forEach(appliance -> {
            logApplianceState(appliance.getName(), appliance.getWear());
        });
    }

    public void close() {
        if (writer != null) {
            writer.close();
        }
        if (eventWriter != null) {
            eventWriter.close();
        }
    }
}
