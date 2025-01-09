package cz.cvut.fel.omo.util;

import cz.cvut.fel.omo.CentralSystem;
import cz.cvut.fel.omo.generators.StatisticsGenerator;
import cz.cvut.fel.omo.models.Floor;
import cz.cvut.fel.omo.models.House;
import cz.cvut.fel.omo.models.Outside;
import cz.cvut.fel.omo.models.Room;
import cz.cvut.fel.omo.models.appliance.*;
import cz.cvut.fel.omo.models.appliance.sensor.SmellSensor;
import cz.cvut.fel.omo.models.creatures.Animal;
import cz.cvut.fel.omo.models.creatures.Creature;
import cz.cvut.fel.omo.models.creatures.Person;
import cz.cvut.fel.omo.models.enums.AnimalType;
import cz.cvut.fel.omo.models.enums.PersonType;
import cz.cvut.fel.omo.models.enums.SportEquipmentType;
import cz.cvut.fel.omo.models.enums.TransportEquipmentType;
import cz.cvut.fel.omo.models.interfaces.EventGenerator;
import cz.cvut.fel.omo.models.managers.TimeManager;
import cz.cvut.fel.omo.models.others.SportEquipment;
import cz.cvut.fel.omo.models.events.Event;
import cz.cvut.fel.omo.models.others.TransportEquipment;
import cz.cvut.fel.omo.patterns.factory.ApplianceFactory;
import cz.cvut.fel.omo.patterns.iterator.EventCollection;
import cz.cvut.fel.omo.patterns.strategy.NightStrategy;
import cz.cvut.fel.omo.patterns.template.ConfigurationTemplate;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@NoArgsConstructor
public class Simulation {
    private final House house = House.getInstance();
    private CentralSystem centralSystem;
    private final TimeManager timeManager = TimeManager.getInstance();

    @Setter
    private ConfigurationTemplate configurationTemplate;

    public void run() {
        StatisticsGenerator statisticsGenerator = new StatisticsGenerator();

        configurationTemplate.configure();
        // Configure the house


        int ticks = 50;
        for (int i = 0; i < ticks; i++) {
            System.out.println("Tick: " + i);

            // Output status information
            System.out.println("----------------------------");
            System.out.println("Time period: " + timeManager.getCurrentTime());
            System.out.println("----------------------------");

            // Update time first
            timeManager.updateTime();

            tick();
            statisticsGenerator.statisticPerTick(house);
        }

        statisticsGenerator.generateStatistics(house);
    }

    private void tick() {
        // Generate events
        System.out.println("Generating by devices:");
        house.getEveryAppliance().forEach(Appliance::generateEvents);
        house.getEveryAppliance().forEach(Appliance::wearDown);

        System.out.println("----------------------------");

        house.getRooms().forEach(Room::tick);

        System.out.println("Room states");
        System.out.println("----------------------------");

        house.getRooms().forEach(room -> {
            System.out.println(room.getName().toUpperCase());
            System.out.println("---------");
            System.out.println(room.getName() + " temperature: " + room.getTemperature());
            System.out.println(room.getSmellLevelString());
            System.out.println("---------");
            System.out.println("Creatures:");
            room.getPeople().forEach(person -> {
                System.out.println(person.getName());
            });
        });

        System.out.println("----------------------------");

        List<Creature> availablePeople = new ArrayList<>(house.getAllAvailablePeople());
        List<Creature> allPeople = new ArrayList<>(house.getEveryPerson());

        allPeople.forEach(EventGenerator::generateEvents);

        // Process events only if the current strategy allows it
        List<Event> handledEvents = new ArrayList<>();

        List<Event> eventPool = CentralSystem.getInstance().getEventPool().getActiveEvents();

        // Process events that are targeted for appliances
        eventPool.forEach(event -> {
            if (event.getTargetType() != Event.EventTargetType.APPLIANCE) {
                return;
            }

            if (event.getTarget() != null && event.getTarget() instanceof Appliance appliance) {
                appliance.handleEvent(event);
                System.out.println("Event " + event.getType() + " handled by " + appliance.getClass().getSimpleName());
                handledEvents.add(event);
            }
        });

        // People process events
        eventPool.forEach(event -> {
            if (event.getTargetType() != Event.EventTargetType.PERSON) {
                return;
            }

            if (!availablePeople.isEmpty()) {
                if (event.getTarget() instanceof Person person) {
                    if (availablePeople.contains(person)) {
                        person.handleEvent(event);
                        availablePeople.remove(person);
                        handledEvents.add(event);
                    }
                } else {
                    Person handler = (Person) availablePeople.getFirst();
                    handler.handleEvent(event);
                    availablePeople.removeFirst();
                    handledEvents.add(event);
                }
            }
        });

        List<Animal> availableAnimals = new ArrayList<>(house.getAllAvailableAnimals());

        System.out.println("----------------------------");
        System.out.println("Available animals:");
        availableAnimals.forEach(animal -> System.out.println(animal.getName()));

        // Process events for animals
        eventPool.forEach(event -> {
            if (event.getTargetType() != Event.EventTargetType.ANIMAL) {
                return;
            }

            if (!availableAnimals.isEmpty()) {
                if (event.getTarget() instanceof Animal animal) {
                    if (availableAnimals.contains(animal)) {
                        animal.handleEvent(event);
                        availableAnimals.remove(animal);
                        handledEvents.add(event);
                    }
                } else {
                    Animal handler = availableAnimals.getFirst();
                    handler.handleEvent(event);
                    availableAnimals.removeFirst();
                    handledEvents.add(event);
                }
            }
        });

        // Remove handled events
        handledEvents.forEach((event -> {
            CentralSystem.getInstance().getEventPool().deleteAllEventsByTypeAndTarget(event.getType(), event.getTarget());
        }));

        // Let remaining people find activities (only during day)
        if (!(timeManager.getCurrentStrategy() instanceof NightStrategy)) {
            availablePeople.forEach(Creature::findAnActivity);
        }

        System.out.println("----------------------------");

        // Rest of the status printing...
        System.out.println("Available sport equipment:");
        CentralSystem.getInstance().getAvailableSportEquipment().forEach(equipment ->
                System.out.println(equipment.getType()));

        System.out.println("----------------------------");
        System.out.println("Available transport equipment:");
        CentralSystem.getInstance().getAvailableTransportEquipment().forEach(equipment ->
                System.out.println(equipment.getType()));

        System.out.println("----------------------------");
        System.out.println("Available to use appliances:");
        CentralSystem.getInstance().getUsableAppliances().forEach(appliance ->
                System.out.println(appliance.getClass().getSimpleName()));

        System.out.println("----------------------------");
    }
}