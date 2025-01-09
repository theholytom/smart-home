package cz.cvut.fel.omo;
import cz.cvut.fel.omo.generators.HouseConfigurationGenerator;
import cz.cvut.fel.omo.patterns.template.JsonConfiguration;
import cz.cvut.fel.omo.util.Simulation;
import java.io.InputStream;

public class Main {
    public static void main(String[] args) {
        try (InputStream inputStream = Main.class.getClassLoader().getResourceAsStream("configuration2.json")) {
            if (inputStream == null) {
                throw new IllegalArgumentException("file.json not found in resources");
            }
            String content = new String(inputStream.readAllBytes());
            System.out.println(content);

            Simulation simulation = new Simulation();
            simulation.setConfigurationTemplate(new JsonConfiguration(content));
            simulation.run();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}