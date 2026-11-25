package myTextGame;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ItemTester {

    @Test
    void setRoom(){
        Item i = new Item("Thing", "A Thing", 0.0, true, false);
        Item si = new Item("Sub-Thing", "Things subthing", 0.0, true, false);
        Room r = new Room("The Room", "A Room");
        i.addSubItem(si);

        i.setRoom(r);

        assertEquals(r, i.getRoom());
        assertEquals(r, si.getRoom());
    }

    @Test
    void exitRoom(){
        Item i = new Item("Thing", "A Thing", 0.0, true, false);
        Item si = new Item("Sub-Thing", "Things subthing", 0.0, true, false);
        Room r = new Room("The Room", "A Room");
        i.addSubItem(si);
        i.setRoom(r);

        i.exitRoom();

        assertNull(i.getRoom());
        assertFalse(r.hasItem(i.getName()));
        assertNull(si.getRoom());
        assertFalse(r.hasItem(si.getName()));
    }

    @Test
    void addSubItem(){
        Item i = new Item("Thing", "A Thing", 0.0, true, false);
        Item si = new Item("Sub-Thing", "Things subthing", 0.0, true, false);

        i.addSubItem(si);

        assertTrue(i.hasSubItem(si.getName()));
        assertEquals(i, si.getSuperItem());
    }

    @Test
    void removeSubItem(){
        Item i = new Item("Thing", "A Thing", 0.0, true, false);
        Item si = new Item("Sub-Thing", "Things subthing", 0.0, true, false);
        i.addSubItem(si);

        i.removeSubItem(si);

        assertFalse(i.hasSubItem(si.getName()));
        assertNull(si.getSuperItem());
    }

    @Test
    void assignSuperItem(){
        Item i = new Item("Thing", "A Thing", 0.0, true, false);
        Item si = new Item("Sub-Thing", "Things subthing", 0.0, true, false);

        si.assignSuperItem(i);

        assertEquals(i, si.getSuperItem());
    }

    @Test
    void exitSuperItem(){
        Item i = new Item("Thing", "A Thing", 0.0, true, false);
        Item si = new Item("Sub-Thing", "Things subthing", 0.0, true, false);
        si.assignSuperItem(i);

        si.exitSuperItem();

        assertNull(si.getSuperItem());
    }

    @Test
    void hasSubItem(){
        Item i = new Item("Thing", "A Thing", 0.0, true, false);
        Item si = new Item("Sub-Thing", "Things subthing", 0.0, true, false);
        Item ssi = new Item("Sub-Sub-Thing", "A deeper subthing", 0.0, true, false);
        i.addSubItem(si);
        si.addSubItem(ssi);

        assertTrue(i.hasSubItem(si.getName()));
        assertTrue(i.hasSubItem(ssi.getName()));
        assertTrue(i.hasSubItem("sub-sub-thing"));
        assertFalse(i.hasSubItem(i.getName()));
        assertTrue(si.hasSubItem(ssi.getName()));
    }

    @Test
    void pickedUp(){
        Item i = new Item("Thing", "A Thing", 0.0, true, false);
        Item si = new Item("Sub-Thing", "Things subthing", 0.0, true, false);
        Guard gc = new Guard("Bob", "Bob the test man", false);
        i.addSubItem(si);

        si.pickedUp(gc);
        assertNull(si.getSuperItem());
        assertFalse(i.hasSubItem(si.getName()));
        assertEquals(gc, si.getHolder());
    }

    @Test
    void dropInCurrentRoom(){
        Item i = new Item("Thing", "A Thing", 0.0, true, false);
        Item si = new Item("Sub-Thing", "Things subthing", 0.0, true, false);
        Guard gc = new Guard("Bob", "Bob the test man", false);
        Room r = new Room("Bob's Room", "A Room that is Bob's");
        i.addSubItem(si);
        r.addItem(i);
        r.addCharacter(gc);
        gc.pickUpItem(si);

        si.dropInCurrentRoom();

        assertNull(si.getHolder());
        assertNull(si.getSuperItem());
        assertEquals(r, si.getRoom());
        assertTrue(r.hasItem(si.getName()));

    }
}
