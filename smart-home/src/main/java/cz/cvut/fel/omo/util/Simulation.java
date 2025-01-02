package cz.cvut.fel.omo.util;

import cz.cvut.fel.omo.models.Floor;
import cz.cvut.fel.omo.models.House;
import cz.cvut.fel.omo.models.Room;
import cz.cvut.fel.omo.models.creatures.Person;
import cz.cvut.fel.omo.models.enums.PersonType;
import cz.cvut.fel.omo.models.appliance.Fridge;
import cz.cvut.fel.omo.models.others.FridgeItem;
import lombok.AllArgsConstructor;


@AllArgsConstructor
public class Simulation {
    private int ticks;

    public void run() {
        House house = House.getInstance();
        Floor floor = new Floor(0);
        Room room = new Room("Kitchen", null, null);
        Fridge fridge = new Fridge();

        house.addFloor(floor);
        floor.addRoom(room);
        room.getAppliances().add(fridge);

        Person daddy = new Person("John", "Doe", PersonType.ADULT);

        fridge.generateEvents();
        daddy.tick();

        for (FridgeItem food : fridge.getFridgeContents()) {
            System.out.println(food.getName() + " " + food.getQuantity());
        }
    }
}
