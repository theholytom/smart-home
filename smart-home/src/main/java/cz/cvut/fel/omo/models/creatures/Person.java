package cz.cvut.fel.omo.models.creatures;

import cz.cvut.fel.omo.util.CentralSystem;
import cz.cvut.fel.omo.loggers.SimulationLogger;
import cz.cvut.fel.omo.models.Area;
import cz.cvut.fel.omo.models.House;
import cz.cvut.fel.omo.models.activity.Activity;
import cz.cvut.fel.omo.models.appliance.*;
import cz.cvut.fel.omo.models.enums.ActivityType;
import cz.cvut.fel.omo.models.enums.PersonType;
import cz.cvut.fel.omo.models.enums.TransportEquipmentType;
import cz.cvut.fel.omo.models.events.Event;
import cz.cvut.fel.omo.models.managers.TimeManager;
import cz.cvut.fel.omo.models.others.Equipment;
import cz.cvut.fel.omo.models.others.FridgeItem;
import cz.cvut.fel.omo.models.others.SportEquipment;
import cz.cvut.fel.omo.models.others.TransportEquipment;
import cz.cvut.fel.omo.patterns.factory.ApplianceFactory;
import cz.cvut.fel.omo.patterns.factory.EventFactory;
import cz.cvut.fel.omo.patterns.objectpool.ObjectPool;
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

    /**
     * Handles events for the person
     * @param event event to handle
     */
    public void handleEvent(Event event) {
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
                    vehicle = shoppingTransportStrategy.getVehicle();
                }
                else if (bikeAvailable) {
                    shoppingTransportStrategy = new BikeTransportStrategy();
                    vehicle = shoppingTransportStrategy.getVehicle();
                }
                else {
                    shoppingTransportStrategy = new FootTransportStrategy();
                }

                if (vehicle != null) {
                    SimulationLogger.getInstance().log(name + " is going shopping with " + vehicle.getName());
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
                        SimulationLogger.getInstance().log(name + " ate " + fridgeItem.getName() + " in " + this.area.getName());
                        toilet += fridgeItem.getToiletValue();
                        hunger = 0;
                        event.setEndTick(TimeManager.getInstance().getCurrentTick());
                        break; // Ukončí cyklus po nalezení jídla
                    }

                    if (fridge1.getFridgeContents().isEmpty()) {
                        SimulationLogger.getInstance().log(name + " found out that fridge in " + this.area.getName() + " is empty");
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
                        SimulationLogger.getInstance().log(name + " is not usable");
                        continue;
                    }

                    toilet.use();

                    SimulationLogger.getInstance().logEventHandle(event);

                    // 50% chance to flush the toilet
                    if (rand.nextDouble() < 0.5) {
                        toilet.flush();
                        SimulationLogger.getInstance().log(name + " flushed the toilet");
                    }
                    else {
                        SimulationLogger.getInstance().log(name + " did not flush the toilet");
                    }

                    event.setEndTick(TimeManager.getInstance().getCurrentTick());

                    break;
                }

                break;

            case NEW_MAIL:

                Mailbox mailbox = (Mailbox) event.getSource();
                mailbox.takeOverMail();
                event.setEndTick(TimeManager.getInstance().getCurrentTick());
                event.setTarget(this);

                SimulationLogger.getInstance().logEventHandle(event);
                break;

            case APPLIANCE_BROKEN:
                Appliance appliance = (Appliance) event.getSource();
                SimulationLogger.getInstance().log(name + " is fixing the appliance: " + appliance.getName());
                appliance.repair();

                event.setEndTick(TimeManager.getInstance().getCurrentTick());
                event.setTarget(this);

                break;
            case BUY_NEW_APPLIANCE:
                Appliance appliance1 = (Appliance) event.getSource();

                // do not buy new blinders
                if (appliance1 instanceof Blinders) return;

                SimulationLogger.getInstance().log(name + " is buying a new appliance: " + appliance1.getName());

                // Mark if it was usable appliance
                boolean wasUsable = CentralSystem.getInstance().getUsableAppliances().contains(appliance1);

                if (wasUsable) {
                    CentralSystem.getInstance().getUsableAppliances().remove(appliance1);
                }

                // Get the appliance room
                Area area = appliance1.getArea();
                System.out.println(appliance1.toString());
                area.getAppliances().remove(appliance1);

                Appliance newAppliance = ApplianceFactory.createAppliance(appliance1.getName());

                area.putAppliance(newAppliance);

                if (wasUsable) {
                    CentralSystem.getInstance().getUsableAppliances().add(newAppliance);
                }

                assert newAppliance != null;
                SimulationLogger.getInstance().log(name + " bought a new appliance: " + newAppliance.getName());

                event.setEndTick(TimeManager.getInstance().getCurrentTick());
                event.setTarget(this);

                break;

            default:
                System.out.println("Person is handling unknown event");
        }
    }

    /**
     * Finds an activity for the person
     */
    public void findAnActivity() {
        ObjectPool<SportEquipment> availableSportEquipment = CentralSystem.getInstance().getAvailableSportEquipment();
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
        ObjectPool<SportEquipment> sportEquipment = CentralSystem.getInstance().getAvailableSportEquipment();

        if (sportEquipment.isEmpty()) {
            SimulationLogger.getInstance().log(name + "wanted to do sport, but no equipment available!");
            return;
        }

        SportEquipment equipment = sportEquipment.borrowObject();
        SimulationLogger.getInstance().log(name + " is doing sport with " + equipment.getName());

        currentActivity = new Activity(3, equipment, ActivityType.SPORT);
    }

    private void useAppliance() {
        // Get first available appliance
        Appliance appliance = CentralSystem.getInstance().getUsableAppliances().getFirst();
        CentralSystem.getInstance().getUsableAppliances().remove(appliance);

        // Turn on the device
        appliance.turnOn();

        currentActivity = new Activity(2, appliance, ActivityType.APPLIANCE_USE);
        SimulationLogger.getInstance().log(name + " is using an " + appliance.getName());
        House.getInstance().movePersonToAppliance(this, appliance);
    }

    /**
     * Generates events for the person
     */
    @Override
    public void generateEvents() {
        if (currentActivity != null) {
            if (currentActivity.getLeftTicks() > 0) {
                currentActivity.setLeftTicks(currentActivity.getLeftTicks() - 1);

                currentActivity.getEquipment().ifPresent(equipment -> {
                    if (currentActivity.getType() == ActivityType.SPORT) {
                        SimulationLogger.getInstance().log(name + " is doing sport with " + equipment.getName());
                    }
                    else if (currentActivity.getType() == ActivityType.SHOPPING) {
                        SimulationLogger.getInstance().log(name + " is shopping for food");
                    }
                    else if (currentActivity.getType() == ActivityType.APPLIANCE_USE) {
                        SimulationLogger.getInstance().log(name + " is using " + equipment.getName());
                    }
                });

            } else {
                if (currentActivity.getType() == ActivityType.SPORT) {
                    SimulationLogger.getInstance().log(name + " finished doing sport with " + currentActivity.getEquipment().get().getName());

                    // Return the equipment
                    CentralSystem.getInstance().getAvailableSportEquipment().returnObject((SportEquipment) currentActivity.getEquipment().orElseThrow());
                }
                else if (currentActivity.getType() == ActivityType.SHOPPING) {
                    if (Objects.requireNonNull(currentActivity.getParentEvent().getType()) == Event.EventType.FRIDGE_LOW_FOOD) {
                        SimulationLogger.getInstance().log(name + " finished shopping for food");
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
                        SimulationLogger.getInstance().log("Person finished shopping");
                    }
                }
                else if (currentActivity.getType() == ActivityType.APPLIANCE_USE) {
                    CentralSystem.getInstance().getUsableAppliances().add((Appliance) currentActivity.getEquipment().orElseThrow());
                    SimulationLogger.getInstance().log(name + " finished using " + currentActivity.getEquipment().orElse(null).getName());

                    Appliance appliance = (Appliance) currentActivity.getEquipment().orElse(null);

                    if (appliance != null) {
                        appliance.turnOff();
                    }
                }

                currentActivity = null;
            }
        }

        // HUNGER
        if (hunger <= 100) {
            int random = rand.nextInt(TimeManager.getInstance().getCurrentStrategy().getHungerIncrement());
            hunger += random;
        }

        if (hunger >= 50) {
            Event.Priority priority = (hunger > 100) ? Event.Priority.CRITICAL : Event.Priority.HIGH;
            Event event = EventFactory.getInstance().createPersonHungryEvent(this, priority);

            if (CentralSystem.getInstance().getEventPool().contains(event)) {
                if (mood > 0) {
                    mood -= 10;
                    System.out.println(name + " is hungry and mood is decreasing");
                }
            }

            CentralSystem.getInstance().getEventPool().addEvent(event);
        }

        // TOILET
        if (toilet >= 30) {
            Event.Priority priority = (toilet > 80) ? Event.Priority.CRITICAL : Event.Priority.HIGH;
            Event event = EventFactory.getInstance().createPersonToiletEvent(this, priority);
            CentralSystem.getInstance().getEventPool().addEvent(event);
        }

        // DEPRESSED
        if (mood <= 30) {
            Event event = EventFactory.getInstance().createPersonDepressedEvent(this);
            CentralSystem.getInstance().getEventPool().addEvent(event);
        }
    }

    public boolean isAvailable() {
        return currentActivity == null;
    }
}