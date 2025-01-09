package cz.cvut.fel.omo.generators;

import cz.cvut.fel.omo.models.House;
import cz.cvut.fel.omo.models.appliance.Appliance;

import java.util.List;

public class StatisticsGenerator {

    private final int pricePerWatt = 10; // CZK
    private final int pricePerLiter = 10; // CZK
    double electricityConsumption = 0;
    double gasConsumption = 0;
    double waterConsumption = 0;

    public String generateStatistics() {
        StringBuilder statistics = new StringBuilder();
        statistics.append("Generating statistics for house\n");

        House.getInstance().getEveryAppliance().forEach(appliance -> {
            statistics.append("Appliance use count: " + appliance.getAllTimeStatistics().getUseCount() + "\n");
            statistics.append("Appliance: " + appliance.getName() + " wear: " + appliance.getWear() + "%\n");
            statistics.append("Appliance: " + appliance.getName() + " electricity consumption: " + appliance.getAllTimeStatistics().getElectricityConsumption() + "W\n");
            statistics.append("Appliance: " + appliance.getName() + " gas consumption: " + appliance.getGasConsumption() + "L\n");
            statistics.append("Appliance: " + appliance.getName() + " water consumption: " + appliance.getWaterConsumption() + "L\n");
            statistics.append("===================\n");

            electricityConsumption += appliance.getAllTimeStatistics().getElectricityConsumption();
            gasConsumption += appliance.getGasConsumption();
            waterConsumption += appliance.getWaterConsumption();
        });

        statistics.append("Total electricity consumption: " + electricityConsumption + "W\n");
        statistics.append("Price: " + electricityConsumption * pricePerWatt + " Kč\n");

        statistics.append("Total gas consumption: " + gasConsumption + "L\n");
        statistics.append("Total water consumption: " + waterConsumption + "L\n");

        statistics.append("Total price: " + (waterConsumption * pricePerLiter) + " Kč\n");

        return statistics.toString();
    }

}
