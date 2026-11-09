package myTextGame;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class GameCharacterTester {

    @Test
    void setRoom(){
        GameCharacter gc = new Guard("Bob", "Guard guarding things", false);
        Room r = new Room("Bob's Room", "The room where Bob is");

        gc.setRoom(r);

        assertEquals(r, gc.getRoom());
    }

    @Test
    void moveRoom(){
        GameCharacter gc = new Guard("Bob", "Guard guarding things", false);
        Room r = new Room("Bob's Room", "The room where Bob is");
        Room out = new Room("Outside", "This is outside Bob's Room");
        Door d1 = new Door("Bob's door", "A door leading outside", false);
        Door d2 = new Door("False Door", "This door will lead nowhere", false);
        Door d3 = new Door("Locked Door", "Bob doesn't know whats back here because its locked", true);
        r.setDoor(d1, 'n');
        r.setDoor(d2, 'e');
        r.setDoor(d3, 's');
        out.setDoor(d1, 's');
        r.addCharacter(gc);

        // Check things are in place
        assertEquals(r, gc.getRoom()); // Character is aware of the room its in
        assertTrue(r.hasCharacter(gc.getName())); // Room is aware of its character

        // Try each move
        assertFalse(gc.moveRoom('w')); // Door doesn't exist
        assertFalse(gc.moveRoom('e')); // Door has not other side
        assertFalse(gc.moveRoom('s')); // Door is locked
        assertTrue(gc.moveRoom('n')); // Should work like normal

        // Check move worked
        assertEquals(out, gc.getRoom()); // gc aware of room
        assertTrue(out.hasCharacter(gc.getName())); // room aware of gc
        assertFalse(r.hasCharacter(gc.getName())); // Old room has no gc
    }

    @Test
    void pickUpItem(){
        GameCharacter gc = new Guard("Bob", "Guard guarding things", false);
        Room r1 = new Room("Bob's Room", "The room where Bob is");
        Room r2 = new Room("Other room", "Room that Bob will not be in");
        Item i1 = new Item("Thing", "Bob's thing that is Bob's because it belongs to bob", 5.0, true, false);
        Item i2 = new Item("Desk", "You cannot pick up a desk", 0.0, false, false);
        Item i3 = new Item("Mini fridge", "Heavy, but can be picked up", 23.0, true, false);
        Item i4 = new Item("Inivisible Thing", "Bob cannot see this thing", 0.0, true, true);
        Item i5 = new Item("Flower", "This flower is in a different room, so Bob can't get it", 0.0, true, false);
        r1.addCharacter(gc);
        r1.addItem(i1);
        r1.addItem(i2);
        r1.addItem(i3);
        r1.addItem(i4);
        r2.addItem(i5);

        // Item 1
        assertTrue(gc.pickUpItem(i1));
        assertFalse(r1.hasItem(i1.getName()));
        assertTrue(gc.hasItem(i1.getName()));
        assertEquals(gc, i1.getHolder());
        assertNull(i1.getRoom());

        // Item 2
        assertFalse(gc.pickUpItem(i2));
        assertTrue(r1.hasItem(i2.getName()));
        assertFalse(gc.hasItem(i2.getName()));
        assertEquals(r1, i2.getRoom());
        assertNull(i2.getHolder());

        // Item 3
        assertFalse(gc.pickUpItem(i3));
        assertTrue(r1.hasItem(i3.getName()));
        assertFalse(gc.hasItem(i3.getName()));
        assertEquals(r1, i3.getRoom());
        assertNull(i3.getHolder());

        // Item 4
        assertFalse(gc.pickUpItem(i4));
        assertTrue(r1.hasItem(i4.getName()));
        assertFalse(gc.hasItem(i4.getName()));
        assertEquals(r1, i4.getRoom());
        assertNull(i4.getHolder());

        // Item 5
        assertFalse(gc.pickUpItem(i5));
        assertTrue(r2.hasItem(i5.getName()));
        assertFalse(gc.hasItem(i5.getName()));
        assertEquals(r2, i5.getRoom());
        assertNull(i5.getHolder());
    }

    @Test
    void dropItem(){
        GameCharacter gc = new Guard("Bob", "Guard guarding things", false);
        Room r1 = new Room("Bob's Room", "The room where Bob is");
        Room r2 = new Room("Other Room", "Destination of the moving thing");
        Door d = new Door("Door", "Its a door", false);
        Item i1 = new Item("Thing", "Bob's thing that is Bob's because it belongs to bob", 0.0, true, false);
        Item i2 = new Item("Move Thing", "Thing Bob needs to put into a different room", 0.0, true, false);
        r1.setDoor(d, 'n');
        r2.setDoor(d, 's');
        r1.addCharacter(gc);
        r1.addItem(i1);
        r1.addItem(i2);
        gc.pickUpItem(i1);
        gc.pickUpItem(i2);

        assertTrue(gc.drop(i1));
        assertFalse(gc.hasItem(i1.getName()));
        assertTrue(r1.hasItem(i1.getName()));
        assertNull(i1.getHolder());
        assertEquals(r1, i1.getRoom());

        gc.moveRoom('n');
        assertTrue(gc.drop(i2));
        assertFalse(gc.hasItem(i2.getName()));
        assertFalse(r1.hasItem(i2.getName()));
        assertTrue(r2.hasItem(i2.getName()));
        assertNull(i2.getHolder());
        assertEquals(r2, i2.getRoom());
    }

    @Test
    void hasItem(){
        GameCharacter gc = new Guard("Bob", "Guard guarding things", false);
        Room r1 = new Room("Bob's Room", "The room where Bob is");
        Item i1 = new Item("Thing", "Bob's thing that is Bob's because it belongs to bob", 0.0, true, false);
        r1.addItem(i1);
        r1.addCharacter(gc);
        gc.pickUpItem(i1);

        assertTrue(gc.hasItem("Thing"));
        assertFalse(gc.hasItem("Not the Thing"));
    }
}
