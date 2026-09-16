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

    @Override
    public String toString(){
        if(locked){
            return "The door is locked";
        } else {
            return "The door is unlocked";
        }
    }
}
