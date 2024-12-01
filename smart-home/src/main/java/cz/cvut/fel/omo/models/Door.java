package cz.cvut.fel.omo.models;

import java.util.List;

public class Door {
    private boolean isOpen;
    private List<Room> connectedRooms;

    public Door() {
        this.isOpen = false;
    }

    public void open() {
        this.isOpen = true;
    }

    public void close() {
        this.isOpen = false;
    }
}
