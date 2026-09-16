package myTextGame;

import java.util.ArrayList;

public class Room {
    private ArrayList<Guard> guards = new ArrayList<Guard>();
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

    @Override
    public String toString(){
        StringBuilder returner = new StringBuilder(name + ": \n" + description + "\n Guards: \n");
        for(Guard g : guards){
            returner.append(g.toString()).append("\n");
        }
        return returner.toString();
    }
}
