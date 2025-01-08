package cz.cvut.fel.omo.models;

import cz.cvut.fel.omo.models.appliance.Appliance;
import cz.cvut.fel.omo.models.creatures.Creature;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Setter
@Getter
public class House {
    private static House INSTANCE;
    private List<Floor> floors;
    private Outside outside;

    private House() {
        floors = new ArrayList<>();
    }

    public static House getInstance() {
        if (INSTANCE == null) {
            INSTANCE = new House();
        }
        return INSTANCE;
    }

    public List<Appliance> getEveryAppliance() {
        return floors.stream()
                .flatMap(floor -> floor.getRooms().stream())
                .flatMap(room -> room.getAppliances().stream())
                .collect(Collectors.toList());
    }

    public List<Creature> getEveryPerson() {
        return floors.stream()
                .flatMap(floor -> floor.getRooms().stream())
                .flatMap(room -> room.getPeople().stream())
                .collect(Collectors.toList());
    }

    public List<Appliance> getAllAppliancesOfTypeCloseToPersonSortedByDistance(
            Class<? extends Appliance> applianceType,
            Creature creature) {
        List<Appliance> nearbyAppliances = new ArrayList<>();
        int creatureFloorIndex = getCreatureFloor(creature);

        if (creatureFloorIndex == -1) {
            return nearbyAppliances;
        }

        // Same room appliances
        floors.stream()
                .flatMap(floor -> floor.getRooms().stream())
                .filter(room -> room.getPeople().contains(creature))
                .forEach(room -> nearbyAppliances.addAll(
                        room.getAppliances().stream()
                                .filter(applianceType::isInstance)
                                .collect(Collectors.toList())
                ));

        // Same floor appliances
        Floor creatureFloor = floors.get(creatureFloorIndex);
        creatureFloor.getRooms().stream()
                .filter(room -> !room.getPeople().contains(creature))
                .forEach(room -> nearbyAppliances.addAll(
                        room.getAppliances().stream()
                                .filter(applianceType::isInstance)
                                .collect(Collectors.toList())
                ));

        // Other floors appliances
        floors.stream()
                .filter(floor -> floor != creatureFloor)
                .flatMap(floor -> floor.getRooms().stream())
                .forEach(room -> nearbyAppliances.addAll(
                        room.getAppliances().stream()
                                .filter(applianceType::isInstance)
                                .collect(Collectors.toList())
                ));

        return nearbyAppliances;
    }

    public List<Appliance> getAllAppliancesByType(Class<? extends Appliance> applianceType) {
        return floors.stream()
                .flatMap(floor -> floor.getRooms().stream())
                .flatMap(room -> room.getAppliances().stream())
                .filter(applianceType::isInstance)
                .collect(Collectors.toList());
    }

    private int getCreatureFloor(Creature creature) {
        for (int i = 0; i < floors.size(); i++) {
            if (floors.get(i).getRooms().stream()
                    .anyMatch(room -> room.getPeople().contains(creature))) {
                return i;
            }
        }
        return -1;
    }

    public List<Room> getRooms() {
        List<Room> rooms = new ArrayList<>();
        for (Floor floor : floors) {
            rooms.addAll(floor.getRooms());
        }
        return rooms;
    }

    public List<Creature> getAllAvailablePeople() {
        List<Creature> people = new ArrayList<>();
        for (Floor floor : floors) {
            for (Room room : floor.getRooms()) {
                for (Creature creature : room.getPeople()) {
                    if (creature.isAvailable()) {
                        people.add(creature);
                    }
                }
            }
        }
        return people;
    }

    public void movePersonToAppliance(Creature creature, Appliance appliance) {
        Area creatureArea = creature.getArea();
        Area applianceArea = appliance.getArea();
        creatureArea.getCreatures().remove(creature);
        applianceArea.putCreature(creature);
        creature.setArea(applianceArea);
    }
}