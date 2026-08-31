package assignment1;

import java.util.ArrayList;

public class Room {
    private ArrayList<Guard> guards = new ArrayList<Guard>();
    private final String name;
    private final String description;

    public Room(String name, String description){
        this.name=name;
        this.description=description;
    }

    public String toString(){
        String returner =  name + ": \n" + description + "\n Guards: \n";
        for(Guard g : guards){
            returner = returner + g.toString() + "\n";
        }
        return returner;
    }

    public void addGuard(Guard g){
        guards.add(g);
        g.setRoom(this);
    }
}
