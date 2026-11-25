package myTextGame;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class RoomTester {

    @Test
    void addCharacter(){
        Guard gc = new Guard("Bob", "Bob the tester", false);
        Room r = new Room("Bob's Room", "The room that belongs to Bob");

        r.addCharacter(gc);

        assertEquals(r, gc.getRoom());
        assertTrue(r.hasCharacter(gc.getName()));
    }

    @Test
    void removeCharacter(){
        Guard gc = new Guard("Bob", "Bob the tester", false);
        Room r = new Room("Bob's Room", "The room that belongs to Bob");
        r.addCharacter(gc);

        r.removeCharacter(gc);

        assertNull(gc.getRoom());
        assertFalse(r.hasCharacter(gc.getName()));
    }

    @Test
    void hasCharacter(){
        Guard gc = new Guard("Bob", "Bob the tester", false);
        Guard og = new Guard("Not Bob", "A Guard that isn't Bob", false);
        Room r = new Room("Bob's Room", "The room that belongs to Bob");
        r.addCharacter(gc);

        assertTrue(r.hasCharacter(gc.getName()));
        assertFalse(r.hasCharacter(og.getName()));
        assertFalse(r.hasCharacter("Lorem Ipsum"));
    }

    @Test
    void addItem(){
        Room r = new Room("Bob's Room", "The room that belongs to Bob");
        Item i = new Item("Thing", "It's a thing", 0.0, true, false);
        Item si = new Item("Sub-Thing", "A things subthing", 0.0, true, false);
        Item ssi = new Item("Sub-Sub-Thing", "A deeper subthing", 0.0, true, false);
        i.addSubItem(si);
        si.addSubItem(ssi);

        r.addItem(i);

        assertTrue(r.hasItem(i.getName()));
        assertTrue(r.hasItem(si.getName()));
        assertTrue(r.hasItem(ssi.getName()));
        assertEquals(r, i.getRoom());
    }

    @Test
    void removeItem(){
        Room r = new Room("Bob's Room", "The room that belongs to Bob");
        Item i = new Item("Thing", "It's a thing", 0.0, true, false);
        r.addItem(i);

        r.removeItem(i);

        assertFalse(r.hasItem(i.getName()));
        assertNull(i.getRoom());
    }

    @Test
    void hasItem(){
        Room r = new Room("Bob's Room", "The room that belongs to Bob");
        Item i = new Item("Thing", "It's a thing", 0.0, true, false);
        Item ni = new Item("Not Thing", "A thing that isn't Thing", 0.0, true, false);
        r.addItem(i);

        assertTrue(r.hasItem(i.getName()));
        assertFalse(r.hasItem(ni.getName()));
        assertFalse(r.hasItem("Lorem Ipsum"));
    }

    @Test
    void getItemFromName(){
        Room r = new Room("Bob's Room", "The room that belongs to Bob");
        Item i = new Item("Thing", "It's a thing", 0.0, true, false);
        Item si = new Item("Sub-Thing", "It's stored in Thing", 0.0, true, false);
        Item ssi = new Item("Sub-Sub-Thing", "It's stored inside Sub-Thing", 0.0, true, false);
        Item ni = new Item("Outside Item", "An Item not in Bob's room", 0.0, true, false);
        i.addSubItem(si);
        si.addSubItem(ssi);
        r.addItem(i);

        assertEquals(i, r.getItemFromName(i.getName()));
        assertEquals(si, r.getItemFromName(si.getName()));
        assertEquals(ssi, r.getItemFromName(ssi.getName()));
        assertEquals(ssi, r.getItemFromName("sub-sub-thing"));
        assertThrows(IllegalArgumentException.class, () -> r.getItemFromName("Lorem Ipsum"));
        assertThrows(IllegalArgumentException.class, () -> r.getItemFromName(ni.getName()));
    }

    @Test
    void getCharacterFromName(){
        Guard gc = new Guard("Bob", "Bob the tester", false);
        Guard og = new Guard("Not Bob", "A Guard that isn't Bob", false);
        Room r = new Room("Bob's Room", "The room that belongs to Bob");
        r.addCharacter(gc);

        assertEquals(gc, r.getCharacterFromName(gc.getName()));
        assertThrows(IllegalArgumentException.class, () -> r.getCharacterFromName(og.getName()));
        assertThrows(IllegalArgumentException.class, () -> r.getCharacterFromName("Lorem Ipsum"));
    }

    @Test
    void hasDoor(){
        Room r = new Room("Bob's Room", "The room that belongs to Bob");
        Door d1 = new Door("Bob's Door", "A Door in Bob's Room", false);
        Door d2 = new Door("Not Bob's Door", "A Door that isn't in Bob's Room", false);
        r.setDoor(d1, 'n');

        assertTrue(r.hasDoor(d1.getName()));
        assertFalse(r.hasDoor(d2.getName()));
        assertFalse(r.hasDoor("Lorem Ipsum"));
    }

    @Test
    void getDoorFromName(){
        Room r = new Room("Bob's Room", "The room that belongs to Bob");
        Door dn = new Door("North Door", "A door pointing North", false);
        Door de = new Door("East Door", "A door pointing East", false);
        Door ds = new Door("South Door", "A door pointing South", false);
        Door dw = new Door("West Door", "A door pointing West", false);
        Door d2 = new Door("Other Door", "A Door not in Bob's room", false);
        r.setDoor(dn, 'n');
        r.setDoor(de, 'e');
        r.setDoor(ds, 's');
        r.setDoor(dw, 'w');

        assertEquals(dn, r.getDoorFromName(dn.getName()));
        assertEquals(de, r.getDoorFromName(de.getName()));
        assertEquals(ds, r.getDoorFromName(ds.getName()));
        assertEquals(dw, r.getDoorFromName(dw.getName()));
        assertNull(r.getDoorFromName(d2.getName()));
        assertNull(r.getDoorFromName("Lorem Ipsum"));
    }

    @Test
    void setDoor(){
        Room r = new Room("Bob's Room", "The room that belongs to Bob");
        Door dn = new Door("North Door", "A door pointing North", false);
        Door de = new Door("East Door", "A door pointing East", false);
        Door ds = new Door("South Door", "A door pointing South", false);
        Door dw = new Door("West Door", "A door pointing West", false);
        Door d2 = new Door("Other Door", "A Door not in Bob's room", false);


        r.setDoor(dn, 'n');
        r.setDoor(de, 'e');
        r.setDoor(ds, 's');
        r.setDoor(dw, 'w');

        assertEquals(dn, r.getDoor('n'));
        assertEquals(de, r.getDoor('e'));
        assertEquals(ds, r.getDoor('s'));
        assertEquals(dw, r.getDoor('w'));
        assertThrows(IllegalArgumentException.class, () -> r.setDoor(d2, 'b'));
    }
}
