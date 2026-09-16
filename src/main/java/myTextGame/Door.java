package myTextGame;

public class Door {
    private Room room1;
    private Room room2;
    private boolean locked;

    public Door(Room r1, Room r2, boolean locked){
        room1 = r1;
        room2 = r2;
        this.locked = locked;
    }

    @Override
    public String toString(){
        if(locked){
            return "The door is locked";
        } else {
            return "The door is unlocked";
        }
    }
}
