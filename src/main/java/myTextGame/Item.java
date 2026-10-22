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
        for(Item i : subItems){
            i.setRoom(r);
        }
    }

    public void exitRoom(){
        if (room != null) {
            room.removeItem(this);
        }
        for(Item i : subItems){
            i.exitRoom();
        }
    }

    public void addSubItem(Item i){
        subItems.add(i);
        i.assignSuperItem(this);
        i.setRoom(this.room);
    }

    public void removeSubItem(Item i){
        subItems.remove(i);
        i.exitSuperItem();
    }

    public void assignSuperItem(Item i){
        superItem = i;
    }

    public void exitSuperItem(){
        superItem = null;
    }

    public double getWeight(){
        return weight;
    }

    public Room getRoom(){
        return room;
    }

    public boolean isCarryable(){
        return carryable;
    }

    public boolean isHidden() {
        return hidden;
    }

    public GameCharacter getHolder(){
        return holder;
    }

    public void pickedUp(GameCharacter holder){
        // Use method when picked up
        /* Checklist
         * + Removed from its superItem
         * + Remove reference to superItem
         * + Removed from its room
         * + Remove reference to the room
         * + Assigned its holder
         * ~ Holder picks it up/adds to inventory
         * (^ Done in the inventory class not here)
         */
        if(superItem != null){
            superItem.removeSubItem(this);
        }
        exitRoom();
        this.holder = holder;

    }

    public void dropInCurrentRoom(){
        Room room  = holder.getRoom();
        room.addItem(this);
        holder = null;
        for(Item i : subItems){
            i.setRoom(room);
            i.holder = null;
        }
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
