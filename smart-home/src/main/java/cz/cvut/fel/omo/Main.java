package cz.cvut.fel.omo;

import cz.cvut.fel.omo.models.House;
import cz.cvut.fel.omo.patterns.template.JsonConfiguration;
import cz.cvut.fel.omo.util.Simulation;

public class Main {
    public static void main(String[] args) {
        String jsonConfig = """
        {
            "floors": [
                {
                    "number": 0,
                    "rooms": [
                        {"name": "Kitchen"},
                        {"name": "Bathroom"},
                        {"name": "Living Room"}
                    ]
                },
                {
                    "number": 1,
                    "rooms": [
                        {"name": "Master Bedroom"},
                        {"name": "Child's Room"},
                        {"name": "Guest Room"}
                    ]
                }
            ],
            "appliances": [
                {"type": "fridge", "room": "Kitchen"},
                {"type": "toilet", "room": "Bathroom"},
                {"type": "window", "room": "Living Room"},
                {"type": "gamingstation", "room": "Child's Room"},
                {"type": "mailbox", "room": "Outside"},
                {"type": "heater", "room": "Living Room"},
                {"type": "heater", "room": "Master Bedroom"},
                {"type": "heater", "room": "Kitchen"},
                {"type": "heater", "room": "Bathroom"},
                {"type": "heater", "room": "Child's Room"},
                {"type": "heater", "room": "Guest Room"}
            ],
            "sensors": [
                {"type": "smell", "room": "Bathroom"},
                {"type": "smell", "room": "Kitchen"},
                {"type": "temperature", "room": "Living Room"},
                {"type": "temperature", "room": "Master Bedroom"},
                {"type": "temperature", "room": "Kitchen"},
                {"type": "temperature", "room": "Bathroom"},
                {"type": "temperature", "room": "Child's Room"},
                {"type": "temperature", "room": "Guest Room"}
            ],
            "creatures": [
                {"type": "adult", "name": "John", "room": "Living Room"},
                {"type": "adult", "name": "Mary", "room": "Kitchen"},
                {"type": "child", "name": "Tom", "room": "Child's Room"},
                {"type": "dog", "name": "Rex", "room": "Living Room"}
            ],
            "equipment": {
                "sport": ["SKATES", "SKIES"],
                "transport": ["BIKE", "CAR"]
            }
        }
        """;

        Simulation simulation = new Simulation();
        simulation.setConfigurationTemplate(new JsonConfiguration(jsonConfig));
        simulation.run();
    }
}