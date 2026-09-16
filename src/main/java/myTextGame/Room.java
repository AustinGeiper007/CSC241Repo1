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
        this.name=name.toUpperCase();
        this.description=description;
    }

    public void addGuard(Guard g){
        guards.add(g);
        g.setRoom(this);
    }

    public void setDoor(Door d, char doorDirection){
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
        StringBuilder returner = new StringBuilder(name + ": \n   " + description + "\nGuards: \n");
        for(Guard g : guards){
            returner.append("   ").append(g.toString()).append("\n");
        }
        if(nDoor!=null){
            returner.append("There is a door to the north. ");
            returner.append(nDoor).append("\n");
        }
        if(eDoor!=null){
            returner.append("There is a door to the east. ");
            returner.append(eDoor).append("\n");
        }
        if(sDoor!=null){
            returner.append("There is a door to the south. ");
            returner.append(sDoor).append("\n");
        }
        if(wDoor!=null){
            returner.append("There is a door to the west. ");
            returner.append(wDoor).append("\n");
        }
        return returner.toString();
    }
}
