package myTextGame;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class DoorTester {

    @Test
    void getOtherSide(){
        Room r1 = new Room("Room1", "The 1 Room");
        Room r2 = new Room("Room2", "The 2 Room");
        Door d = new Door("Door", "Door between rooms 1 and 2", false);
        d.setRoom(r1); d.setRoom(r2);

        assertEquals(r2, d.getOtherSide(r1));
        assertEquals(r1, d.getOtherSide(r2));
    }

    @Test
    void unlock(){
        Door d = new Door("Door", "", true);

        d.unlock();

        assertFalse(d.isLocked());
    }

    @Test
    void lock(){
        Door d = new Door("Door", "", false);

        d.lock();

        assertTrue(d.isLocked());
    }

    @Test
    void toggleLock(){
        Door d1 = new Door("", "", true);
        Door d2 = new Door("", "", false);

        d1.toggleLock();
        d2.toggleLock();

        assertFalse(d1.isLocked());
        assertTrue(d2.isLocked());
    }

    @Test
    void getName(){
        Door door = new Door("Door1", "Desc1", false);

        assertEquals("Door1", door.getName());
    }

    @Test
    void isLocked(){
        Door d = new Door("Door", "", true);

        assertTrue(d.isLocked());
    }
}
