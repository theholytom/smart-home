package cz.cvut.fel.omo.util;

import cz.cvut.fel.omo.models.Floor;
import cz.cvut.fel.omo.models.House;
import cz.cvut.fel.omo.models.Room;
import cz.cvut.fel.omo.models.creatures.Person;
import cz.cvut.fel.omo.models.enums.PersonType;
import cz.cvut.fel.omo.models.equipment.appliance.Fridge;
import cz.cvut.fel.omo.models.events.Event;
import cz.cvut.fel.omo.models.others.Food;
import lombok.AllArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@AllArgsConstructor
public class Simulation {
    private int ticks;

    public void run() {
        House house = House.getInstance();
        Floor floor = new Floor(0);
        Room room = new Room("Kitchen", null, null, null);
        Fridge fridge = new Fridge(new ArrayList<>());

        house.addFloor(floor);
        floor.addRoom(room);
        room.getAppliances().add(fridge);

        Person daddy = new Person("John", "Doe", PersonType.ADULT);
        fridge.subscribe(daddy);

        fridge.generateEvents();
        daddy.tick();

        for (Food food : fridge.getFoodList()) {
            System.out.println(food.getName() + " " + food.getQuantity());
        }
    }
}
