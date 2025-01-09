package cz.cvut.fel.omo.patterns.facade;

import cz.cvut.fel.omo.generators.FileSaver;
import cz.cvut.fel.omo.generators.HouseConfigurationGenerator;
import cz.cvut.fel.omo.generators.StatisticsGenerator;

public class FinalDataGenerator {
    private FileSaver fs;
    private HouseConfigurationGenerator hcg;
    private StatisticsGenerator sg;

    public FinalDataGenerator() {
        fs = new FileSaver();
        hcg = new HouseConfigurationGenerator();
        sg = new StatisticsGenerator();
    }

    public void generateData() {
        fs.saveToFile(sg.generateStatistics(), "statistics.txt");
        fs.saveToFile(hcg.generateHouseConfig(), "house.txt");
    }
}
