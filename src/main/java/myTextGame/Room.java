package myTextGame;

import java.util.ArrayList;

public class Room {
    private final ArrayList<Guard> guards = new ArrayList<>();
    private final String name;
    private final String description;
    private Door nDoor;
    private Door eDoor;
    private Door sDoor;
    private Door wDoor;

    public Room(String name, String description){
        this.name=name;
        this.description=description;
    }

    public void addGuard(Guard g){
        guards.add(g);
        g.setRoom(this);
    }

    public void addDoor(Door d, char doorDirection){
        d.setRoom(this);
        if(doorDirection=='n'){
            nDoor = d;
        } else if(doorDirection=='e'){
            eDoor = d;
        } else if(doorDirection=='s'){
            sDoor = d;
        } else if(doorDirection=='w'){
            wDoor = d;
        }
    }

    @Override
    public String toString(){
        StringBuilder returner = new StringBuilder(name + ": \n" + description + "\n Guards: \n");
        for(Guard g : guards){
            returner.append(g.toString()).append("\n");
        }
        if(nDoor!=null){
            returner.append("There is a door to the north");
            returner.append(nDoor.toString()).append("\n");
        }
        if(eDoor!=null){
            returner.append("There is a door to the east");
            returner.append(eDoor.toString()).append("\n");
        }
        if(sDoor!=null){
            returner.append("There is a door to the south");
            returner.append(sDoor.toString()).append("\n");
        }
        if(wDoor!=null){
            returner.append("There is a door to the west");
            returner.append(wDoor.toString()).append("\n");
        }
        return returner.toString();
    }
}
