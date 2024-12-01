package cz.cvut.fel.omo.models;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
public class Floor {

    private int level;

    private List<Room> rooms;

    public Floor(int level){
        this.rooms = new ArrayList<>();
        this.level = level;
    }

    public void addRoom(Room room){
        rooms.add(room);
    }

    /**
     * finds room by its name
     * @param name name of room
     * @return room instance
     */
    public Room getRoom(String name){
        for(Room room : rooms){
            if(room.getName().equals(name)){
                return room;
            }
        }
        throw new IllegalArgumentException("no room called " + name);
    }
}
