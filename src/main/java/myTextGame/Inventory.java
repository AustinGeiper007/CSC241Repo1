package myTextGame;

import java.util.ArrayList;

public class Inventory {
    private final ArrayList<Item> itemsArray = new ArrayList<>();
    private double currentWeight = 0.0;
    private double maxWeight;
    private final GameCharacter owner;

    /**
     * Inventory class for GameCharacters to store their items in
     * @param owner GameCharacter who possesses this inventory
     */
    public Inventory(GameCharacter owner){
        this.maxWeight = 25.0;
        this.owner = owner;
    }

    /**
     * Getter for the index of an Item in the Invetory's ArrayList. This is for accessing that data outside of the class to the GameCharacter may use it
     * @param i Item object to be searched for
     * @return int Index of the Item in the ArrayList
     */
    public int getIdxOf(Item i){
        return itemsArray.indexOf(i);
    }

    /**
     * Adds an Item Object to the ArrayList storing items, updates the weight value, and updates the Item on its position
     * @param i Item to be picked up
     * @return Boolean, for success of pick-up
     */
    public boolean addItem(Item i){
        // Returns boolean based on whether item was added to inventory and adds it if it can
        if((currentWeight + i.getWeight() > maxWeight) || !i.isCarryable() || (owner.getRoom() != i.getRoom())){
            return false;
        } else {
            itemsArray.add(i);
            currentWeight += i.getWeight();
            i.pickedUp(owner);
            return true;
        }
    }

    /**
     * Drops the item and places it into the current room
     * @param idx Index of the item being dropped in the inventory
     * @return Boolean value indicating whether or not the item was successfully dropped
     */
    public boolean dropItem(int idx){
        if (idx >= 0 && idx < itemsArray.size()) {
            Item item = itemsArray.get(idx);
            itemsArray.remove(idx);
            item.dropInCurrentRoom();
            currentWeight -= item.getWeight();
            return true;
        } else {
            return false;
        }
    }

    @Override
    public String toString(){
        StringBuilder output = new StringBuilder("\nInventory(" + currentWeight + "/" + maxWeight + "): ");
        for(Item i : itemsArray){
            output.append("\n").append(i.toString());
        }
        return output.toString();
    }
}
