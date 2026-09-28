package myTextGame;

public class Door implements Inspectable {
    private String name;
    private String description;
    private Room room1;
    private Room room2;
    private boolean locked;

    public Door(String name, String description){
        this.name = name;
        this.description = description;
        locked = false;
    }

    public Door(String name, String description, boolean locked){
        this.name = name;
        this.description = description;
        this.locked = locked;
    }

    public void setRoom(Room r){
        if(room1==null){
            room1 = r;
        } else if(room2==null){
            room2 = r;
        }
    }

    public void setRoom(Room r, int roomNum){
        if(roomNum==1){
            room1 = r;
        } else if(roomNum==2){
            room2 = r;
        }
    }

    public void unlock(){
        locked = false;
    }

    public void lock(){
        locked = true;
    }

    public void toggleLock(){
        if(locked){
            unlock();
        }else{
            lock();
        }
    }

    public String getName(){
        return name;
    }

    @Override
    public String inspectString() {
        return "";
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
