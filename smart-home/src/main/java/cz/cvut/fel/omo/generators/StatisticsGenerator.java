package cz.cvut.fel.omo.generators;

import cz.cvut.fel.omo.models.House;
import cz.cvut.fel.omo.models.appliance.Appliance;

import java.util.List;

public class StatisticsGenerator {

    double electricityConsumption = 0;

    public void statisticPerTick(House house) {
        List<Appliance> appliance = house.getEveryAppliance();

        for (Appliance a : appliance) {
            electricityConsumption += a.getElectricityConsumption();
        }
    }
    public void generateStatistics(House house) {
        System.out.println("Generating statistics for house");

        for (int i = 0; i < house.getRooms().size(); i++) {
            System.out.println("Room " + i + " has " + house.getRooms().get(i).getAppliances().size() + " appliances");
        }

        System.out.println("Total electricity consumption: " + electricityConsumption + "W");
    }
}
