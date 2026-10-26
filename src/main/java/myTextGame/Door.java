package myTextGame;

public class Door implements Inspectable {
    private String name;
    private String description;
    private Room room1;
    private Room room2;
    private boolean locked;

    /**
     * Door object. Used to connect and move between rooms. Can be locked or unlocked
     * @param name The name of the Door as seen by the player. Used primarily in parsing
     * @param description The description of the door as seen by the player
     * @param locked Boolean value for whether the door is locked and needs a key to open
     */
    public Door(String name, String description, boolean locked){
        this.name = name;
        this.description = description;
        this.locked = locked;
    }

    /**
     * Assigns the given room to 1 of the 2 room instance variables. Assigns to the first open one
     * @param r Room to be assigned
     */
    public void setRoom(Room r){
        if(room1==null){
            room1 = r;
        } else if(room2==null){
            room2 = r;
        }
    }

    /**
     * Takes a Room object, and returns whichever it isn't, to funcitonally get the other side of the door
     * @param current Used for Room on the current side of the door
     * @return Room object on the opposite side of the input room object
     */
    public Room getOtherSide(Room current){
        if(current == room1){
            return room2;
        } else if(current == room2){
            return room1;
        } else {
            throw new IllegalArgumentException();
        }
    }

    /**
     * Assigns the given room to a specific slot. Best suited for overriding an already assigned room. Throws IndexOutOfBounds if slot is not 1 or 2
     * @param r Room to be assigned
     * @param roomNum Which slot the room will be assigned to
     */
    public void setRoom(Room r, int roomNum){
        if(roomNum==1){
            room1 = r;
        } else if(roomNum==2){
            room2 = r;
        } else {
            throw new IndexOutOfBoundsException();
        }
    }

    /**
     * Unlocks the door.
     */
    public void unlock(){
        locked = false;
    }

    /**
     * Locks the door.
     */
    public void lock(){
        locked = true;
    }

    /**
     * Toggles the locked status of the door
     */
    public void toggleLock(){
        if(locked){
            unlock();
        }else{
            lock();
        }
    }

    /**
     * Getter for the doors name. Used for checking if doors match
     * @return A String value for the doors name
     */
    public String getName(){
        return name;
    }

    @Override
    public String inspectString() {
        return "";
    }

    @Override
    public String toString(){
        return name + "[Locked: " + locked + "]: " + description;
    }
}
