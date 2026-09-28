package myTextGame;

import java.util.ArrayList;

public class Room implements Inspectable {
    private final ArrayList<GameCharacter> gameCharacters = new ArrayList<>();
    private final ArrayList<Item> items = new ArrayList<>();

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

    public void addCharacter(GameCharacter c){
        gameCharacters.add(c);
        c.setRoom(this);
    }

    public void addItem(Item i){
        items.add(i);
        i.setRoom(this);
    }

    public void setDoor(Door d, char doorDirection){
        d.setRoom(this);
        if(doorDirection=='n'){
            nDoor = d;
            d.setRoom(this);
        } else if(doorDirection=='e'){
            eDoor = d;
            d.setRoom(this);
        } else if(doorDirection=='s'){
            sDoor = d;
            d.setRoom(this);
        } else if(doorDirection=='w'){
            wDoor = d;
            d.setRoom(this);
        }
    }

    @Override
    public String toString(){
        StringBuilder returner = new StringBuilder(name.toUpperCase() + ": " + description + "\nOccupants: \n");
        for(GameCharacter c : gameCharacters){
            returner.append("   ").append(c.toString()).append("\n");
        }
        returner.append("Items: \n");
        for(Item i : items){
            if(!i.hidden){
                returner.append("   ").append(i.toString()).append("\n");
            }
        }
        returner.append("Doors: \n");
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

    @Override
    public String inspectString() {
        return "";
    }
}
