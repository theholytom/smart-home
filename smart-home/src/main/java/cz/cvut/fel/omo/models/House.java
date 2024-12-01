package cz.cvut.fel.omo.models;

import lombok.Getter;

import java.util.ArrayList;
import java.util.List;

public class House {

    //Singleton
    private static House INSTANCE;

    @Getter
    private final List<Floor> floors = new ArrayList<>();

    private House() {
    }

    public static House getInstance() {
        if (INSTANCE == null)
            INSTANCE = new House();
        return INSTANCE;
    }
}
