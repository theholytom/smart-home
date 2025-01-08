package cz.cvut.fel.omo.util;

import cz.cvut.fel.omo.CentralSystem;
import cz.cvut.fel.omo.generators.StatisticsGenerator;
import cz.cvut.fel.omo.models.Floor;
import cz.cvut.fel.omo.models.House;
import cz.cvut.fel.omo.models.Room;
import cz.cvut.fel.omo.models.appliance.Appliance;
import cz.cvut.fel.omo.models.appliance.GamingStation;
import cz.cvut.fel.omo.models.appliance.Toilet;
import cz.cvut.fel.omo.models.appliance.sensor.SmellSensor;
import cz.cvut.fel.omo.models.creatures.Creature;
import cz.cvut.fel.omo.models.creatures.Person;
import cz.cvut.fel.omo.models.enums.PersonType;
import cz.cvut.fel.omo.models.appliance.Fridge;
import cz.cvut.fel.omo.models.enums.SportEquipmentType;
import cz.cvut.fel.omo.models.enums.TransportEquipmentType;
import cz.cvut.fel.omo.models.interfaces.EventGenerator;
import cz.cvut.fel.omo.models.managers.TimeManager;
import cz.cvut.fel.omo.models.others.FridgeItem;
import cz.cvut.fel.omo.models.others.SportEquipment;
import cz.cvut.fel.omo.models.events.Event;
import cz.cvut.fel.omo.models.others.TransportEquipment;
import cz.cvut.fel.omo.patterns.strategy.NightStrategy;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@NoArgsConstructor
public class Simulation {
    private final House house = House.getInstance();
    private CentralSystem centralSystem;
    private final TimeManager timeManager = TimeManager.getInstance();

    public void run() {
        StatisticsGenerator statisticsGenerator = new StatisticsGenerator();

        Floor floor = new Floor(0);
        Room kitchen = new Room("Kitchen", null);

        Room kitchen2 = new Room("Kitchen", null);

        Room bathroom = new Room("Bathroom", null);

        Fridge fridge = new Fridge();
        fridge.setElectricityConsumption(1);
        fridge.turnOn();

        Fridge fridge2 = new Fridge();
        fridge2.setElectricityConsumption(1);
        fridge2.turnOn();

        Toilet toilet = new Toilet();
        toilet.setElectricityConsumption(2);
        toilet.turnOn();

        GamingStation gamingStation = new GamingStation();
        gamingStation.setElectricityConsumption(3);
        gamingStation.turnIdle();

        CentralSystem.getInstance().getUsableAppliances().add(gamingStation);

        SmellSensor smellSensor = new SmellSensor();

        CentralSystem.getInstance().getAvailableSportEquipment().add(
                new SportEquipment(SportEquipmentType.SKATES));
        CentralSystem.getInstance().getAvailableSportEquipment().add(
                new SportEquipment(SportEquipmentType.SKIES));

        CentralSystem.getInstance().getAvailableTransportEquipment().add(new TransportEquipment(TransportEquipmentType.BIKE));
        CentralSystem.getInstance().getAvailableTransportEquipment().add(new TransportEquipment(TransportEquipmentType.CAR));

        house.getFloors().add(floor);

        floor.addRoom(kitchen);
        floor.addRoom(kitchen2);
        floor.addRoom(bathroom);

        kitchen.putAppliance(toilet);
        kitchen.putAppliance(fridge);
        kitchen.addSensor(smellSensor);
        kitchen.putAppliance(gamingStation);

        kitchen2.putAppliance(fridge2);
        List<FridgeItem> fridgeItems = new ArrayList<>();
        fridgeItems.add(new FridgeItem("Milk", 1));
        fridgeItems.add(new FridgeItem("Eggs", 2));
        fridgeItems.add(new FridgeItem("Cheese", 3));

        fridge2.addFoods(fridgeItems);

        Person daddy = new Person("John", PersonType.ADULT);
        Person mommy = new Person("Casey", PersonType.ADULT);
        Person son = new Person("Tom", PersonType.CHILD);

        kitchen.putCreature(daddy);
        kitchen.putCreature(mommy);
        kitchen.putCreature(son);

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
        System.out.println("----------------------------");

        house.getRooms().forEach(Room::tick);

        System.out.println("Room states");
        System.out.println("----------------------------");

        house.getRooms().forEach(room -> {
            System.out.println(room.getName().toUpperCase());
            System.out.println(room.getName() + " temperature: " + room.getTemperature());
            System.out.println(room.getSmellLevelString());
            System.out.println("Creatures in this room: ");
            room.getCreatures().forEach(creature -> {
                System.out.println(creature.getName());
            });

        });

        System.out.println("----------------------------");

        List<Creature> availablePeople = new ArrayList<>(house.getAllAvailablePeople());
        List<Creature> allPeople = new ArrayList<>(house.getEveryPerson());

        allPeople.forEach(EventGenerator::generateEvents);

        // Process events only if the current strategy allows it
        List<Event> handledEvents = new ArrayList<>();

        // Process events that are targeted for appliances
        CentralSystem.getInstance().getEventPool().forEach(event -> {
            // Skip non-critical events during night
            if (event.getTarget() != null && event.getTarget() instanceof Appliance appliance) {
                appliance.handleEvent(event);
                System.out.println("Event " + event.getType() + " handled by " + appliance.getClass().getSimpleName());
                handledEvents.add(event);
            }
        });

        // People process events
        CentralSystem.getInstance().getEventPool().forEach(event -> {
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

        // Remove handled events
        handledEvents.forEach((event -> {
            CentralSystem.getInstance().getEventPool().removeEvent(event);
        }));

        // Let remaining people find activities (only during day)
        if (!(timeManager.getCurrentStrategy() instanceof NightStrategy)) {
            availablePeople.forEach(Creature::findAnActivity);
        }

        // Take wear down of appliances
        house.getEveryAppliance().forEach(Appliance::wearDown);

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
        System.out.println("Appliance states:");
        house.getEveryAppliance().forEach(appliance -> {
            System.out.println(appliance.getClass().getSimpleName() + " state: " + appliance.getMaxWearing());
            System.out.println(appliance.getClass().getSimpleName() + " electricity consumption: " + appliance.getElectricityConsumption());
        });

        System.out.println("----------------------------");
    }
}