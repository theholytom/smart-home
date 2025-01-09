package cz.cvut.fel.omo.patterns.template;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import cz.cvut.fel.omo.models.Floor;
import cz.cvut.fel.omo.models.Outside;
import cz.cvut.fel.omo.models.Room;
import cz.cvut.fel.omo.models.appliance.Appliance;
import cz.cvut.fel.omo.models.appliance.Fridge;
import cz.cvut.fel.omo.models.appliance.Mailbox;
import cz.cvut.fel.omo.models.appliance.sensor.SmellSensor;
import cz.cvut.fel.omo.models.appliance.sensor.TemperatureSensor;
import cz.cvut.fel.omo.models.creatures.Animal;
import cz.cvut.fel.omo.models.creatures.Creature;
import cz.cvut.fel.omo.models.creatures.Person;
import cz.cvut.fel.omo.models.enums.AnimalType;
import cz.cvut.fel.omo.models.enums.PersonType;
import cz.cvut.fel.omo.models.enums.SportEquipmentType;
import cz.cvut.fel.omo.models.enums.TransportEquipmentType;
import cz.cvut.fel.omo.models.others.SportEquipment;
import cz.cvut.fel.omo.models.others.TransportEquipment;
import cz.cvut.fel.omo.patterns.factory.ApplianceFactory;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class JsonConfiguration extends ConfigurationTemplate {
    private final JsonNode config;

    public JsonConfiguration(String jsonContent) {
        ObjectMapper mapper = new ObjectMapper();
        try {
            this.config = mapper.readTree(jsonContent);
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Failed to parse JSON configuration", e);
        }
    }

    @Override
    protected List<Floor> configureFloors() {
        List<Floor> floors = new ArrayList<>();
        JsonNode floorsNode = config.get("floors");

        if (floorsNode != null && floorsNode.isArray()) {
            for (JsonNode floorNode : floorsNode) {
                int floorNumber = floorNode.get("number").asInt();
                Floor floor = new Floor(floorNumber);
                floors.add(floor);
                house.getFloors().add(floor);
            }
        }

        return floors;
    }

    @Override
    protected Map<Floor, List<Room>> configureRooms() {
        Map<Floor, List<Room>> floorRooms = new HashMap<>();
        JsonNode floorsNode = config.get("floors");

        if (floorsNode != null && floorsNode.isArray()) {
            for (JsonNode floorNode : floorsNode) {
                int floorNumber = floorNode.get("number").asInt();
                Floor floor = house.getFloors().stream()
                        .filter(f -> f.getLevel() == floorNumber)
                        .findFirst()
                        .orElseThrow();

                List<Room> rooms = new ArrayList<>();
                JsonNode roomsNode = floorNode.get("rooms");

                if (roomsNode != null && roomsNode.isArray()) {
                    for (JsonNode roomNode : roomsNode) {
                        String name = roomNode.get("name").asText();
                        Room room = createRoom(name);
                        rooms.add(room);
                        floor.addRoom(room);
                    }
                }

                floorRooms.put(floor, rooms);
            }
        }

        return floorRooms;
    }

    @Override
    protected void configureAppliances() {
        JsonNode appliancesNode = config.get("appliances");
        if (appliancesNode != null && appliancesNode.isArray()) {
            for (JsonNode applianceNode : appliancesNode) {
                String type = applianceNode.get("type").asText();
                String roomName = applianceNode.get("room").asText();

                System.out.println("Creating appliance: " + type + " in room: " + roomName);

                if (type.equals("mailbox")) {
                    Appliance mailbox = ApplianceFactory.createMailbox();
                    Outside.getInstance().putAppliance(mailbox);
                    continue;
                }

                Room targetRoom = house.getRooms().stream()
                        .filter(room -> room.getName().equals(roomName))
                        .findFirst()
                        .orElseThrow(
                                () -> new IllegalArgumentException("Room not found: " + roomName)
                        );

                Appliance appliance = switch (type.toLowerCase()) {
                    case "fridge" -> ApplianceFactory.createFridge();
                    case "toilet" -> ApplianceFactory.createToilet();
                    case "window" -> ApplianceFactory.createWindow();
                    case "gamingstation" -> ApplianceFactory.createGamingStation();
                    case "tv" -> ApplianceFactory.createTV();
                    case "treadmill" -> ApplianceFactory.createTreadmill();
                    case "heater" -> ApplianceFactory.createHeater();
                    case "mailbox" -> {
                        Mailbox mailbox = ApplianceFactory.createMailbox();
                        Outside.getInstance().putAppliance(mailbox);
                        yield mailbox;
                    }
                    default -> throw new IllegalArgumentException("Unknown appliance type: " + type);
                };

                targetRoom.putAppliance(appliance);
            }
        }
    }

    @Override
    protected void configureCreatures() {
        JsonNode creaturesNode = config.get("creatures");
        if (creaturesNode != null && creaturesNode.isArray()) {
            for (JsonNode creatureNode : creaturesNode) {
                String type = creatureNode.get("type").asText();
                String name = creatureNode.get("name").asText();
                String roomName = creatureNode.get("room").asText();

                Room targetRoom = house.getRooms().stream()
                        .filter(room -> room.getName().equals(roomName))
                        .findFirst()
                        .orElseThrow();

                Creature creature = switch (type.toLowerCase()) {
                    case "adult" -> new Person(name, PersonType.ADULT);
                    case "child" -> new Person(name, PersonType.CHILD);
                    case "dog" -> new Animal(name, AnimalType.DOG);
                    default -> throw new IllegalArgumentException("Unknown creature type: " + type);
                };

                targetRoom.putCreature(creature);
            }
        }
    }

    @Override
    protected void configureSensors() {
        JsonNode sensorsArray = config.get("sensors");
        if (sensorsArray != null) {
            for (JsonNode sensorNode : sensorsArray) {
                String type = sensorNode.get("type").asText();
                String roomName = sensorNode.get("room").asText();

                Room targetRoom = house.getRooms().stream()
                        .filter(room -> room.getName().equals(roomName))
                        .findFirst()
                        .orElseThrow(() -> new IllegalArgumentException("Room not found: " + roomName));

                switch (type.toLowerCase()) {
                    case "smell" -> targetRoom.addSensor(new SmellSensor());
                    case "temperature" -> targetRoom.addSensor(new TemperatureSensor(10, 30));
                    default -> throw new IllegalArgumentException("Unknown sensor type: " + type);
                }
            }
        }
    }

    @Override
    protected void configureEquipment() {
        JsonNode equipmentNode = config.get("equipment");
        if (equipmentNode != null) {
            JsonNode sportNode = equipmentNode.get("sport");
            if (sportNode != null && sportNode.isArray()) {
                for (JsonNode item : sportNode) {
                    String type = item.asText();
                    SportEquipmentType equipType = SportEquipmentType.valueOf(type.toUpperCase());
                    centralSystem.getAvailableSportEquipment().addToObjectPool(
                            new SportEquipment(equipType)
                    );
                }
            }

            JsonNode transportNode = equipmentNode.get("transport");
            if (transportNode != null && transportNode.isArray()) {
                for (JsonNode item : transportNode) {
                    String type = item.asText();
                    TransportEquipmentType equipType = TransportEquipmentType.valueOf(type.toUpperCase());
                    centralSystem.getAvailableTransportEquipment().add(
                            new TransportEquipment(equipType)
                    );
                }
            }
        }
    }
}