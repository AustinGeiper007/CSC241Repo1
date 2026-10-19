package myTextGame;

import java.util.ArrayList;

public class Item implements Inspectable {
    protected final String name;
    protected final String description;

    protected final double weight;
    protected final boolean carryable;
    protected boolean hidden;

    protected Room room;
    protected Item superItem;
    protected ArrayList<Item> subItems = new ArrayList<>();
    protected GameCharacter holder = null;

    public Item(String name, String description, double weight, boolean carryable, boolean hidden){
        this.name = name;
        this.description = description;
        this.weight = weight;
        this.carryable = carryable;
        this.hidden = hidden;
    }

    public void setRoom(Room r){
        this.room = r;
    }

    public void addSubItem(Item i){
        subItems.add(i);
        i.assignSuperItem(this);
    }

    public void assignSuperItem(Item i){
        superItem = i;
    }

    public double getWeight(){
        return weight;
    }

    @Override
    public String inspectString() {
        return "";
    }

    @Override
    public String toString(){
        StringBuilder returner = new StringBuilder("+ " + name + ": " + description + "\n      Weight: " + weight + "\n      Can be carried: " + carryable);
        if(!subItems.isEmpty()){
            returner.append("\n      Sub-Items: ");
        }
        for(Item i: subItems){
            returner.append("\n      ").append(i.toString());
        }
        return returner.toString();
    }
}
