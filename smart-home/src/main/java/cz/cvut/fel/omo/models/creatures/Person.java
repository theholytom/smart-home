package cz.cvut.fel.omo.models.creatures;

import cz.cvut.fel.omo.CentralSystem;
import cz.cvut.fel.omo.models.House;
import cz.cvut.fel.omo.models.activity.Activity;
import cz.cvut.fel.omo.models.appliance.Appliance;
import cz.cvut.fel.omo.models.appliance.Mailbox;
import cz.cvut.fel.omo.models.appliance.Toilet;
import cz.cvut.fel.omo.models.enums.ActivityType;
import cz.cvut.fel.omo.models.enums.PersonType;
import cz.cvut.fel.omo.models.appliance.Fridge;
import cz.cvut.fel.omo.models.enums.TransportEquipmentType;
import cz.cvut.fel.omo.models.events.Event;
import cz.cvut.fel.omo.models.managers.TimeManager;
import cz.cvut.fel.omo.models.others.Equipment;
import cz.cvut.fel.omo.models.others.FridgeItem;
import cz.cvut.fel.omo.models.others.SportEquipment;
import cz.cvut.fel.omo.models.others.TransportEquipment;
import cz.cvut.fel.omo.patterns.factory.EventFactory;
import cz.cvut.fel.omo.patterns.strategy.BikeTransportStrategy;
import cz.cvut.fel.omo.patterns.strategy.CarTransportStrategy;
import cz.cvut.fel.omo.patterns.strategy.FootTransportStrategy;
import cz.cvut.fel.omo.patterns.strategy.ShoppingTransportStrategy;
import lombok.*;

import java.util.*;

@Getter
@Setter
@ToString
public class Person extends Creature {
    private PersonType type;
    private int hunger;
    private int toilet;
    private int mood;
    private Activity currentActivity;
    Random rand = new Random();

    public Person(String name, PersonType type) {
        super(name);
        this.type = type;
        this.hunger = 50;
        this.mood = 100;
    }

    public void handleEvent(Event event) {
        System.out.println(name + " is handling event: " + event.getType() + " event target: " + event.getTarget());

        House house = House.getInstance();
        switch (event.getType()) {
            case FRIDGE_LOW_FOOD:
                List<TransportEquipment> getAvailableTransportEquipment = CentralSystem.getInstance().getAvailableTransportEquipment();

                Fridge fridge = (Fridge) event.getSource();
                fridge.setBeingFilled(true);

                ShoppingTransportStrategy shoppingTransportStrategy;

                // First we check if car is available
                boolean carAvailable = getAvailableTransportEquipment.stream().anyMatch(transportEquipment -> transportEquipment.getType().equals(TransportEquipmentType.CAR));
                boolean bikeAvailable = getAvailableTransportEquipment.stream().anyMatch(transportEquipment -> transportEquipment.getType().equals(TransportEquipmentType.BIKE));

                Equipment vehicle = null;
                if (carAvailable) {
                    shoppingTransportStrategy = new CarTransportStrategy();
                    System.out.println("Car is available");
                    vehicle = shoppingTransportStrategy.getVehicle();
                }
                else if (bikeAvailable) {
                    shoppingTransportStrategy = new BikeTransportStrategy();
                    System.out.println("Bike is available");
                    vehicle = shoppingTransportStrategy.getVehicle();
                }
                else {
                    shoppingTransportStrategy = new FootTransportStrategy();
                    System.out.println("No transport equipment available");
                }

                if (vehicle != null) {
                    System.out.println(name + " is going shopping with " + vehicle.getName());
                    CentralSystem.getInstance().getAvailableTransportEquipment().remove(vehicle);
                }

                currentActivity = new Activity(shoppingTransportStrategy.getTicks(), vehicle, ActivityType.SHOPPING);
                currentActivity.setParentEvent(event);
                break;

            case PERSON_HUNGRY:
                house = House.getInstance();
                House finalHouse = house;

                for (Appliance appliance : house.getAllAppliancesOfTypeCloseToPersonSortedByDistance(Fridge.class, this)) {
                    Fridge fridge1 = (Fridge) appliance;
                    Optional<FridgeItem> foodOptional = fridge1.takeOutFood();

                    // We move the creature to the fridge
                    house.movePersonToAppliance(this, fridge1);

                    if (foodOptional.isPresent()) {
                        FridgeItem fridgeItem = foodOptional.get();
                        System.out.println(name + " is eating " + fridgeItem.getName());
                        toilet += fridgeItem.getToiletValue();
                        hunger = 0;
                        event.setEndTick(TimeManager.getInstance().getCurrentTick());
                        break; // Ukončí cyklus po nalezení jídla
                    }

                    if (fridge1.getFridgeContents().isEmpty()) {
                        System.out.println("Fridge is empty");
                    }
                }

                break;

            case PERSON_TOILET:
                toilet = 0;

                house = House.getInstance();

                for (Appliance appliance : house.getAllAppliancesOfTypeCloseToPersonSortedByDistance(Toilet.class, this)) {
                    Toilet toilet = (Toilet) appliance;

                    // Assign the person to the toilet
                    house.movePersonToAppliance(this, toilet);

                    if (toilet.isHasContent()) {
                        System.out.println("Toilet is occupied");
                        continue;
                    }

                    toilet.use();

                    // 50% chance to flush the toilet
                    if (rand.nextDouble() < 0.5) {
                        toilet.flush();
                        System.out.println("Person flushed the toilet");
                    }
                    else {
                        System.out.println("Person did not flush the toilet");
                    }

                    event.setEndTick(TimeManager.getInstance().getCurrentTick());

                    break;
                }

                break;

            case NEW_MAIL:

                Mailbox mailbox = (Mailbox) event.getSource();

                System.out.println(name + " went to get new mail");

                mailbox.takeOverMail();

                System.out.println("The mail was taken over by " + name);

                event.setEndTick(TimeManager.getInstance().getCurrentTick());

            case APPLIANCE_BROKEN:
                Appliance appliance = (Appliance) event.getSource();
                System.out.println(name + " is fixing the appliance: " + appliance.getName());
                appliance.repair();

                event.setEndTick(TimeManager.getInstance().getCurrentTick());
                break;

            default:
                System.out.println("Person is handling unknown event");
        }
    }

    public void findAnActivity() {
        List<SportEquipment> availableSportEquipment = CentralSystem.getInstance().getAvailableSportEquipment();
        List<Appliance> usableAppliances = CentralSystem.getInstance().getUsableAppliances();

        // If both are available, 50/50 chance
        if (!availableSportEquipment.isEmpty() && !usableAppliances.isEmpty()) {
            Random rand = new Random();
            if (rand.nextDouble() < 0.5) {
                doSport();
            } else {
                useAppliance();
            }
        }
        // If only sports equipment is available
        else if (!availableSportEquipment.isEmpty()) {
            doSport();
        }
        // If only appliances are available
        else if (!usableAppliances.isEmpty()) {
            useAppliance();
        }
        else {
            System.out.println(name + ": No activity available");
        }
    }

    private void doSport() {
        List<SportEquipment> sportEquipment = CentralSystem.getInstance().getAvailableSportEquipment();

        if (sportEquipment.isEmpty()) {
            System.out.println("No sport equipment available");
            return;
        }

        int randomIndex = rand.nextInt(sportEquipment.size());
        SportEquipment equipment = sportEquipment.get(randomIndex);
        System.out.println(name + " is doing sport with " + equipment.getName());

        CentralSystem.getInstance().getAvailableSportEquipment().remove(equipment);
        currentActivity = new Activity(3, equipment, ActivityType.SPORT);
    }

    private void useAppliance() {
        // Get first available appliance
        Appliance appliance = CentralSystem.getInstance().getUsableAppliances().getFirst();
        CentralSystem.getInstance().getUsableAppliances().remove(appliance);

        // TODO Vracet do idle stavu nebo do vypnuteho
        appliance.turnOn();

        currentActivity = new Activity(2, appliance, ActivityType.APPLIANCE_USE);
        System.out.println(name + " is using an " + appliance.getName());
    }

    @Override
    public void generateEvents() {
        if (currentActivity != null) {
            if (currentActivity.getLeftTicks() > 0) {
                currentActivity.setLeftTicks(currentActivity.getLeftTicks() - 1);

                currentActivity.getEquipment().ifPresent(equipment -> {
                    if (currentActivity.getType() == ActivityType.SPORT) {
                        System.out.println(name + " is doing sport with " + equipment.getName());
                    }
                    else if (currentActivity.getType() == ActivityType.SHOPPING) {
                        System.out.println(name + " is shopping");
                    }
                    else if (currentActivity.getType() == ActivityType.APPLIANCE_USE) {
                        System.out.println(name + " is using an " + equipment.getName());
                    }
                });

            } else {
                if (currentActivity.getType() == ActivityType.SPORT) {
                    System.out.println(name + " finished doing sport with " + currentActivity.getEquipment().getClass());

                    // Return the equipment
                    CentralSystem.getInstance().getAvailableSportEquipment().add((SportEquipment) currentActivity.getEquipment().orElseThrow());
                }
                else if (currentActivity.getType() == ActivityType.SHOPPING) {
                    if (Objects.requireNonNull(currentActivity.getParentEvent().getType()) == Event.EventType.FRIDGE_LOW_FOOD) {
                        System.out.println(name + " finished shopping for food");
                        Fridge fridge = (Fridge) currentActivity.getParentEvent().getSource();
                        fridge.addFood(new FridgeItem("Apple", 5));
                        fridge.addFood(new FridgeItem("Banana", 10));
                        fridge.addFood(new FridgeItem("Orange", 5));
                        fridge.addFood(new FridgeItem("Milk", 19));
                        fridge.addFood(new FridgeItem("Cheese", 30));
                        fridge.setBeingFilled(false);

                        if (currentActivity.getEquipment().isPresent()) {
                            CentralSystem.getInstance().getAvailableTransportEquipment().add((TransportEquipment) currentActivity.getEquipment().orElseThrow());
                        }

                    } else {
                        System.out.println("Person finished shopping");
                    }
                }
                else if (currentActivity.getType() == ActivityType.APPLIANCE_USE) {
                    CentralSystem.getInstance().getUsableAppliances().add((Appliance) currentActivity.getEquipment().orElseThrow());
                    System.out.println(name + " finished using an appliance");

                    Appliance appliance = (Appliance) currentActivity.getEquipment().orElse(null);
                    if (appliance != null) {
                        appliance.turnOff();
                    }
                }

                currentActivity = null;
            }
        }

        if (hunger <= 100) {
            int random = rand.nextInt(10);
            hunger += random;
        }

        System.out.println(name + " is hungry " + hunger + "%");
        System.out.println(name + " toilet need is " + toilet + "%");

        if (hunger >= 50) {
            Event.Priority priority = (hunger > 100) ? Event.Priority.CRITICAL : Event.Priority.HIGH;
            Event event = EventFactory.getInstance().createPersonHungryEvent(this, priority);

            if (CentralSystem.getInstance().getEventPool().contains(event)) {
                if (mood > 0) {
                    mood -= 10;
                }
            }

            CentralSystem.getInstance().getEventPool().addEvent(event);
        }

        if (toilet >= 30) {
            Event.Priority priority = (toilet > 80) ? Event.Priority.CRITICAL : Event.Priority.HIGH;
            Event event = EventFactory.getInstance().createPersonToiletEvent(this, priority);
            CentralSystem.getInstance().getEventPool().addEvent(event);
        }

        if (mood <= 0) {
            Event event = EventFactory.getInstance().createPersonDepressedEvent(this);
            CentralSystem.getInstance().getEventPool().addEvent(event);
            System.out.println(name + " is depressed");
        }
    }

    public boolean isAvailable() {
        return currentActivity == null;
    }
}