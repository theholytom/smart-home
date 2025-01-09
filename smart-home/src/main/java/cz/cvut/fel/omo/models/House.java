package cz.cvut.fel.omo.models;

import cz.cvut.fel.omo.models.appliance.Appliance;
import cz.cvut.fel.omo.models.creatures.Animal;
import cz.cvut.fel.omo.models.creatures.Creature;
import cz.cvut.fel.omo.models.creatures.Person;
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
        List <Appliance> appliances = floors.stream()
                .flatMap(floor -> floor.getRooms().stream())
                .flatMap(room -> room.getAppliances().stream())
                .collect(Collectors.toList());

        // Now we get outside appliances
        appliances.addAll(Outside.getInstance().getAppliances());

        return appliances;
    }

    public List<Person> getEveryPerson() {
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

    public List<Person> getAllAvailablePeople() {
        List<Person> people = new ArrayList<>();
        for (Floor floor : floors) {
            for (Room room : floor.getRooms()) {
                for (Person person : room.getPeople()) {
                    if (person.isAvailable()) {
                        people.add(person);
                    }
                }
            }
        }
        return people;
    }

    public List<Animal> getAllAnimals() {
        List<Animal> animals = new ArrayList<>();
        for (Floor floor : floors) {
            for (Room room : floor.getRooms()) {
                animals.addAll(room.getAnimals());
            }
        }
        return animals;
    }

    public List<Animal> getAllAvailableAnimals() {
        List<Animal> animals = new ArrayList<>();
        for (Floor floor : floors) {
            for (Room room : floor.getRooms()) {
                for (Animal animal : room.getAnimals()) {
                    if (animal.isAvailable()) {
                        animals.add(animal);
                    }
                }
            }
        }
        return animals;
    }

    public void movePersonToAppliance(Creature creature, Appliance appliance) {
        Area creatureArea = creature.getArea();
        Area applianceArea = appliance.getArea();
        System.out.println(creature.getName() + " is moving to " + appliance.getName());
        System.out.println(applianceArea.getName());
        creatureArea.getCreatures().remove(creature);
        applianceArea.putCreature(creature);
    }
}