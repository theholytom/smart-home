package cz.cvut.fel.omo.patterns.template;// XmlConfiguration.java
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
import cz.cvut.fel.omo.patterns.template.ConfigurationTemplate;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import org.xml.sax.InputSource;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class XMLConfiguration extends ConfigurationTemplate {
    private final Document document;

    public XMLConfiguration(String xmlContent) {
        try {
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();
            document = builder.parse(new InputSource(new StringReader(xmlContent)));
        } catch (Exception e) {
            throw new RuntimeException("Failed to parse XML configuration", e);
        }
    }

    @Override
    protected List<Floor> configureFloors() {
        List<Floor> floors = new ArrayList<>();
        NodeList floorNodes = document.getElementsByTagName("floor");

        for (int i = 0; i < floorNodes.getLength(); i++) {
            Element floorElement = (Element) floorNodes.item(i);
            int floorNumber = Integer.parseInt(floorElement.getAttribute("number"));
            Floor floor = new Floor(floorNumber);
            floors.add(floor);
            house.getFloors().add(floor);
        }

        return floors;
    }

    @Override
    protected Map<Floor, List<Room>> configureRooms() {
        Map<Floor, List<Room>> floorRooms = new HashMap<>();
        NodeList floorNodes = document.getElementsByTagName("floor");

        for (int i = 0; i < floorNodes.getLength(); i++) {
            Element floorElement = (Element) floorNodes.item(i);
            int floorNumber = Integer.parseInt(floorElement.getAttribute("number"));

            Floor floor = house.getFloors().stream()
                    .filter(f -> f.getLevel() == floorNumber)
                    .findFirst()
                    .orElseThrow();

            List<Room> rooms = new ArrayList<>();
            NodeList roomNodes = floorElement.getElementsByTagName("room");

            for (int j = 0; j < roomNodes.getLength(); j++) {
                Element roomElement = (Element) roomNodes.item(j);
                String name = roomElement.getAttribute("name");
                Room room = new Room(name, new ArrayList<>());
                rooms.add(room);
                floor.addRoom(room);
            }

            floorRooms.put(floor, rooms);
        }

        return floorRooms;
    }

    @Override
    protected void configureAppliances() {
        NodeList applianceNodes = document.getElementsByTagName("appliance");

        for (int i = 0; i < applianceNodes.getLength(); i++) {
            Element applianceElement = (Element) applianceNodes.item(i);
            String type = applianceElement.getAttribute("type");
            String roomName = applianceElement.getAttribute("room");

            Room targetRoom = house.getRooms().stream()
                    .filter(room -> room.getName().equals(roomName))
                    .findFirst()
                    .orElseThrow();

            Appliance appliance = switch (type.toLowerCase()) {
                case "fridge" -> {
                    Fridge fridge = new Fridge();
                    fridge.setElectricityConsumption(1);
                    fridge.turnOn();
                    yield fridge;
                }
                case "toilet" -> ApplianceFactory.createToilet();
                case "window" -> ApplianceFactory.createWindow();
                case "gamingstation" -> ApplianceFactory.createGamingStation();
                case "treadmill" -> ApplianceFactory.createTreadmill();
                case "tv" -> ApplianceFactory.createTV();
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

    @Override
    protected void configureCreatures() {
        NodeList creatureNodes = document.getElementsByTagName("creature");

        for (int i = 0; i < creatureNodes.getLength(); i++) {
            Element creatureElement = (Element) creatureNodes.item(i);
            String type = creatureElement.getAttribute("type");
            String name = creatureElement.getAttribute("name");
            String roomName = creatureElement.getAttribute("room");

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

    @Override
    protected void configureSensors() {
        NodeList sensorNodes = document.getElementsByTagName("sensor");

        for (int i = 0; i < sensorNodes.getLength(); i++) {
            Element sensorElement = (Element) sensorNodes.item(i);
            String type = sensorElement.getAttribute("type");
            String roomName = sensorElement.getAttribute("room");

            Room targetRoom = house.getRooms().stream()
                    .filter(room -> room.getName().equals(roomName))
                    .findFirst()
                    .orElseThrow(() -> new IllegalArgumentException("Room not found: " + roomName));

            switch (type.toLowerCase()) {
                case "smell" -> targetRoom.addSensor(new SmellSensor());
                case "temperature" -> targetRoom.addSensor(new TemperatureSensor(10, 30));
                // Add other sensor types here
                default -> throw new IllegalArgumentException("Unknown sensor type: " + type);
            }
        }
    }

    @Override
    protected void configureEquipment() {
        NodeList sportNodes = document.getElementsByTagName("sport");
        for (int i = 0; i < sportNodes.getLength(); i++) {
            Element sportElement = (Element) sportNodes.item(i);
            String type = sportElement.getAttribute("type");
            SportEquipmentType equipType = SportEquipmentType.valueOf(type.toUpperCase());
            centralSystem.getAvailableSportEquipment().addToObjectPool(
                    new SportEquipment(equipType)
            );
        }

        NodeList transportNodes = document.getElementsByTagName("transport");
        for (int i = 0; i < transportNodes.getLength(); i++) {
            Element transportElement = (Element) transportNodes.item(i);
            String type = transportElement.getAttribute("type");
            TransportEquipmentType equipType = TransportEquipmentType.valueOf(type.toUpperCase());
            centralSystem.getAvailableTransportEquipment().add(
                    new TransportEquipment(equipType)
            );
        }
    }
}