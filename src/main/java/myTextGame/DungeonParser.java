package myTextGame;

import org.xml.sax.Attributes;
import org.xml.sax.helpers.DefaultHandler;

import java.util.ArrayList;

public class DungeonParser extends DefaultHandler {
    private ArrayList<Room> rooms = new ArrayList<>();

    // Temp storage
    // Doors
    private boolean locked;
    private Room r1;
    private Room r2;
    // GC
    private String characterName;
    private String characterDescription;
    private Room characterRoom;
    // NPC
    private boolean busy;
    // Guard
    // Maid
    // Item
    private String itemName;
    private String itemDescription;
    private double weight;
    private boolean carryable;
    private boolean hidden;
    private Room itemRoom;
    private Item superItem;
    private boolean withinSuperItem;
    // Key
    private String keyDoorString;
    // Room
    private Room activeRoom;
    private String roomName;
    private String roomDescription;
    private Door nDoor;
    private Door eDoor;
    private Door sDoor;
    private Door wDoor;

    public void startDocument() {
        System.out.println("Start of document");
    }

    public void startElement(String uri, String localName, String qName, Attributes attributes) {
        System.out.println("Start of element: " + qName);
        for (int i = 0; i < attributes.getLength(); i++) {
            System.out.println("Attribute name: " + attributes.getLocalName(i) + ", value: " + attributes.getValue(i));
        }
    }

    public void characters(char[] ch, int start, int length) {
        System.out.println("Characters: " + new String(ch, start, length));
    }

    public void endElement(String uri, String localName, String qName) {
        System.out.println("End of element: " + qName);
    }

    public void endDocument() {
        System.out.println("End of document");
    }
}

