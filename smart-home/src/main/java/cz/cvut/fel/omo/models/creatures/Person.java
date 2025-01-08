package cz.cvut.fel.omo.models.creatures;

import cz.cvut.fel.omo.CentralSystem;
import cz.cvut.fel.omo.models.House;
import cz.cvut.fel.omo.models.activity.Activity;
import cz.cvut.fel.omo.models.appliance.Appliance;
import cz.cvut.fel.omo.models.appliance.Toilet;
import cz.cvut.fel.omo.models.enums.ActivityType;
import cz.cvut.fel.omo.models.enums.PersonType;
import cz.cvut.fel.omo.models.appliance.Fridge;
import cz.cvut.fel.omo.models.enums.TransportEquipmentType;
import cz.cvut.fel.omo.models.events.Event;
import cz.cvut.fel.omo.models.others.Equipment;
import cz.cvut.fel.omo.models.others.FridgeItem;
import cz.cvut.fel.omo.models.others.SportEquipment;
import cz.cvut.fel.omo.models.others.TransportEquipment;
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

    private String firstName;
    private String lastName;
    private PersonType type;
    private int hunger;
    private int toilet;
    private Activity currentActivity;
    Random rand;

    public Person(String firstName, String lastName, PersonType type) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.type = type;
        this.hunger = 50;
        this.rand = new Random();
    }

    public void handleEvent(Event event) {
        System.out.println(firstName + " is handling event: " + event.getType());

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
                    System.out.println(firstName + " is going shopping with " + vehicle.getName());
                    CentralSystem.getInstance().getAvailableTransportEquipment().remove(vehicle);
                }

                currentActivity = new Activity(shoppingTransportStrategy.getTicks(), vehicle, ActivityType.SHOPPING);
                currentActivity.setParentEvent(event);
                break;

            case PERSON_HUNGRY:
                house = House.getInstance();
                house.getAllAppliancesOfTypeCloseToPersonSortedByDistance(Fridge.class, this).forEach(appliance -> {
                    Fridge fridge1 = (Fridge) appliance;
                    Optional<FridgeItem> foodOptional = fridge1.takeOutFood();
                    foodOptional.ifPresent(fridgeItem -> System.out.println(firstName + " is eating " + fridgeItem.getName()));
                    foodOptional.ifPresent(fridgeItem -> toilet += fridgeItem.getToiletValue());
                    if (foodOptional.isPresent()) {
                        hunger = 0;
                        return;
                    }
                    if (fridge1.getFridgeContents().isEmpty()) {
                        System.out.println("Fridge is empty");
                    }
                });
                break;

            case PERSON_TOILET:
                toilet = 0;

                house = House.getInstance();
                house.getAllAppliancesOfTypeCloseToPersonSortedByDistance(Toilet.class, this).forEach(appliance -> {
                    Toilet toilet1 = (Toilet) appliance;
                    toilet1.use();

                    // 50/50 chance to flush the toilet
                    double random = rand.nextDouble();

                    if (random < 0.5) {
                        toilet1.flush();
                        System.out.println(firstName + " flushed the toilet");
                    }
                    else {
                        System.out.println(firstName + " did not flush the toilet. OH NO");
                    }
                });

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
            System.out.println(firstName + ": No activity available");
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
        System.out.println(firstName + " is doing sport with " + equipment.getName());

        CentralSystem.getInstance().getAvailableSportEquipment().remove(equipment);
        currentActivity = new Activity(3, equipment, ActivityType.SPORT);
    }

    private void useAppliance() {
        // Get first available appliance
        Appliance appliance = CentralSystem.getInstance().getUsableAppliances().getFirst();
        CentralSystem.getInstance().getUsableAppliances().remove(appliance);

        currentActivity = new Activity(2, appliance, ActivityType.APPLIANCE_USE);
        System.out.println(firstName + " is using an " + appliance.getName());
    }

    @Override
    public void generateEvents() {
        if (currentActivity != null) {
            if (currentActivity.getLeftTicks() > 0) {
                currentActivity.setLeftTicks(currentActivity.getLeftTicks() - 1);

                currentActivity.getEquipment().ifPresent(equipment -> {
                    if (currentActivity.getType() == ActivityType.SPORT) {
                        System.out.println(firstName + " is doing sport with " + equipment.getName());
                    }
                    else if (currentActivity.getType() == ActivityType.SHOPPING) {
                        System.out.println(firstName + " is shopping");
                    }
                    else if (currentActivity.getType() == ActivityType.APPLIANCE_USE) {
                        System.out.println(firstName + " is using an " + equipment.getName());
                    }
                });

            } else {
                if (currentActivity.getType() == ActivityType.SPORT) {
                    System.out.println(firstName + " finished doing sport with " + currentActivity.getEquipment().getClass());

                    // Return the equipment
                    CentralSystem.getInstance().getAvailableSportEquipment().add((SportEquipment) currentActivity.getEquipment().orElseThrow());
                }
                else if (currentActivity.getType() == ActivityType.SHOPPING) {
                    if (Objects.requireNonNull(currentActivity.getParentEvent().getType()) == Event.EventType.FRIDGE_LOW_FOOD) {
                        System.out.println(firstName + " finished shopping for food");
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
                }

                currentActivity = null;
            }
        }

        if (hunger <= 100) {
            int random = rand.nextInt(10);
            hunger += random;
        }

        System.out.println(firstName + " is hungry " + hunger + "%");
        System.out.println(firstName + " toilet need is " + toilet + "%");

        if (hunger >= 50) {
            Event.Priority priority = (hunger > 100) ? Event.Priority.CRITICAL : Event.Priority.HIGH;
            Event event = new Event(Event.EventType.PERSON_HUNGRY, this, this, CentralSystem.getInstance().getCurrentTick(), priority);
            CentralSystem.getInstance().getEventPool().addEvent(event);
        }

        if (toilet >= 30) {
            Event.Priority priority = (toilet > 80) ? Event.Priority.CRITICAL : Event.Priority.HIGH;
            Event event = new Event(Event.EventType.PERSON_TOILET, this, this, CentralSystem.getInstance().getCurrentTick(), priority);
            CentralSystem.getInstance().getEventPool().addEvent(event);
        }
    }

    public boolean isAvailable() {
        return currentActivity == null;
    }
}