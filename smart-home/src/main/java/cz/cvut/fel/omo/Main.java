package cz.cvut.fel.omo;

import cz.cvut.fel.omo.models.House;
import cz.cvut.fel.omo.util.Simulation;

public class Main {
    public static void main(String[] args) {
        Simulation simulation = new Simulation(10);
        simulation.run();
    }
}