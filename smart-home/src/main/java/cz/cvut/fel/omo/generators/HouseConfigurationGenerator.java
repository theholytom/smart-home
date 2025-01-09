package cz.cvut.fel.omo.generators;

import cz.cvut.fel.omo.models.*;
import cz.cvut.fel.omo.models.appliance.*;
import cz.cvut.fel.omo.models.creatures.*;
import java.util.ArrayList;
import java.util.List;

public class HouseConfigurationGenerator {
    private House house;
    private StringBuilder configReport;

    public HouseConfigurationGenerator() {
        this.house = House.getInstance();
        this.configReport = new StringBuilder();
    }

    public String generateHouseConfig() {
        configReport.append("House Configuration Report\n");
        configReport.append("========================\n\n");

        // Generate floors configuration
        generateFloorsConfig();

        // Generate summary statistics
        generateSummaryStatistics();

        return configReport.toString();
    }

    private void generateFloorsConfig() {
        List<Floor> floors = house.getFloors();
        configReport.append("Floors: ").append(floors.size()).append("\n");

        for (int i = 0; i < floors.size(); i++) {
            Floor floor = floors.get(i);
            configReport.append("\nFloor ").append(i + 1).append("\n");
            configReport.append("-----------------\n");
            generateRoomsConfig(floor);
        }
    }

    private void generateRoomsConfig(Floor floor) {
        List<Room> rooms = floor.getRooms();
        configReport.append("Rooms: ").append(rooms.size()).append("\n");

        for (Room room : rooms) {
            configReport.append("\nRoom: ").append(room.getName()).append("\n");

            // Appliances in room
            configReport.append("  Appliances:\n");
            for (Appliance appliance : room.getAppliances()) {
                configReport.append("    - ").append(appliance.getName())
                        .append(" (").append(appliance.getClass().getSimpleName()).append(")\n");
            }

            // People in room
            configReport.append("  People:\n");
            for (Person person : room.getPeople()) {
                configReport.append("    - ").append(person.getName())
                        .append(" (Available: ").append(person.isAvailable()).append(")\n");
            }

            // Animals in room
            configReport.append("  Animals:\n");
            for (Animal animal : room.getAnimals()) {
                configReport.append("    - ").append(animal.getName())
                        .append(" (Available: ").append(animal.isAvailable()).append(")\n");
            }
        }
    }

    private void generateSummaryStatistics() {
        configReport.append("\nHouse Summary Statistics\n");
        configReport.append("=====================\n");

        // Total appliances
        List<Appliance> allAppliances = house.getEveryAppliance();
        configReport.append("Total Appliances: ").append(allAppliances.size()).append("\n");

        // Total people
        List<Person> allPeople = house.getEveryPerson();
        configReport.append("Total People: ").append(allPeople.size()).append("\n");

        // Available people
        List<Person> availablePeople = house.getAllAvailablePeople();
        configReport.append("Available People: ").append(availablePeople.size()).append("\n");

        // Total animals
        List<Animal> allAnimals = house.getAllAnimals();
        configReport.append("Total Animals: ").append(allAnimals.size()).append("\n");

        // Available animals
        List<Animal> availableAnimals = house.getAllAvailableAnimals();
        configReport.append("Available Animals: ").append(availableAnimals.size()).append("\n");
    }

    // Utility method to save configuration to file
    public void saveConfigToFile(String filePath) {
        try {
            java.nio.file.Files.write(
                    java.nio.file.Paths.get(filePath),
                    configReport.toString().getBytes()
            );
        } catch (java.io.IOException e) {
            System.err.println("Error saving configuration to file: " + e.getMessage());
        }
    }
}