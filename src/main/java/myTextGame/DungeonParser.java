package myTextGame;

import org.xml.sax.Attributes;
import org.xml.sax.helpers.DefaultHandler;

import java.util.ArrayList;

public class DungeonParser extends DefaultHandler {
    private ArrayList<Room> rooms = new ArrayList<>();

    /* Things to parse checklist
     * + Rooms
     * + Players
     * + Maid
     * + Guard
     * - Doors
     * + Items
     * + Subitems
     * - Keys
     */

    // <editor-fold desc="Temp Var Store">
    // <editor-fold desc="Doors">
    private boolean locked;
    private Room r1;
    private Room r2;
    // Doors </editor-fold>
    // <editor-fold desc="GC">
    private String characterName;
    private String characterDesc;
    private GameCharacter activeGC;
    // <editor-fold desc="NPC">
    private boolean busy;
    // <editor-fold desc="Guard">
    // Guard </editor-fold>
    // <editor-fold desc="Maid">
    // Maid </editor-fold>
    // NPC </editor-fold>
    // <editor-fold desc="Player">
    // Player </editor-fold>
    // GC </editor-fold>
    // <editor-fold desc="Item">
    private String itemName;
    private String itemDesc;
    private double weight;
    private boolean carryable;
    private boolean hidden;
    // Items will be assumed to be superItems, unless superItem != null, then they will be stored in subItem
    // ONLY WORKS FOR SUB ITEMS OF DEPTH 1!!!
    private Item superItem;
    private Item subItem;
    // <editor-fold desc="Key">
    private String keyDoorString;
    // Key </editor-fold>
    // Item </editor-fold>
    // <editor-fold desc="Room">
    private Room activeRoom;
    private String roomName;
    private String roomDesc;
    private Door nDoor;
    private Door eDoor;
    private Door sDoor;
    private Door wDoor;
    // Room </editor-fold>
    // Temp Var Store </editor-fold>

    public void startDocument() {
//        System.out.println("Start of document");
    }

    public void startElement(String uri, String localName, String qName, Attributes attributes) {
//        System.out.println("Start of element: " + qName);
//        for (int i = 0; i < attributes.getLength(); i++) {
//            System.out.println("Attribute name: " + attributes.getLocalName(i) + ", value: " + attributes.getValue(i));
//        }
        switch (qName) {
            case "room" -> {
                roomName = attributes.getValue("name");
                roomDesc = attributes.getValue("description");
                activeRoom = new Room(roomName, roomDesc);
            }
            case "player" -> {
                characterName = attributes.getValue("name");
                characterDesc = attributes.getValue("description");
                activeGC = new Player(characterName, characterDesc);
            }
            case "maid" -> {
                characterName = attributes.getValue("name");
                characterDesc = attributes.getValue("description");
                if (attributes.getValue("cleaning").equals("true")) {
                    busy = true;
                } else {
                    busy = false;
                }
                activeGC = new Maid(characterName, characterDesc, busy);
            }
            case "guard" -> {
                characterName = attributes.getValue("name");
                characterDesc = attributes.getValue("description");
                if (attributes.getValue("sleeping").equals("true")) {
                    busy = true;
                } else {
                    busy = false;
                }
                activeGC = new Guard(characterName, characterDesc, busy);
            }
            case "item" -> {
                // WARNING: ONLY WORKS FOR DEPTH-1 SUB-ITEMS
                if (superItem == null) {
                    itemName = attributes.getValue("name");
                    itemDesc = attributes.getValue("description");
                    weight = Double.parseDouble(attributes.getValue("weight"));
                    if (attributes.getValue("carryable").equals("true")) {
                        carryable = true;
                    } else {
                        carryable = false;
                    }
                    if (attributes.getValue("hidden").equals("true")) {
                        hidden = true;
                    } else {
                        hidden = false;
                    }
                    superItem = new Item(itemName, itemDesc, weight, carryable, hidden);
                } else {
                    itemName = attributes.getValue("name");
                    itemDesc = attributes.getValue("description");
                    weight = Double.parseDouble(attributes.getValue("weight"));
                    if (attributes.getValue("carryable").equals("true")) {
                        carryable = true;
                    } else {
                        carryable = false;
                    }
                    if (attributes.getValue("hidden").equals("true")) {
                        hidden = true;
                    } else {
                        hidden = false;
                    }
                    subItem = new Item(itemName, itemDesc, weight, carryable, hidden);
                    superItem.addSubItem(subItem);
                }
            }
        }
    }

    public void endElement(String uri, String localName, String qName) {
//        System.out.println("End of element: " + qName);
        switch (qName) {
            case "room" -> {
                rooms.add(activeRoom);
                roomName = "";
                roomDesc = "";
                activeRoom = null;
            }
            case "player" -> {
                activeRoom.addCharacter(activeGC);
                activeGC.setRoom(activeRoom);
                characterName = "";
                characterDesc = "";
                activeGC = null;
            }
            case "maid", "guard" -> {
                activeRoom.addCharacter(activeGC);
                activeGC.setRoom(activeRoom);
                characterName = "";
                characterDesc = "";
                busy = false;
                activeGC = null;
            }
            case "item" -> {
                itemName = "";
                itemDesc = "";
                weight = 0.0;
                carryable = false;
                hidden = false;
                if (subItem != null) {
                    subItem = null;
                } else {
                    activeRoom.addItem(superItem);
                    superItem = null;
                }
            }
        }
    }

    public void endDocument() {
//        System.out.println("End of document");
        for(Room r : rooms){
            System.out.println(r);
        }
    }
}

