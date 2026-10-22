package myTextGame;

import java.util.ArrayList;

public class Inventory {
    private final ArrayList<Item> itemsArray = new ArrayList<>();
    private double currentWeight = 0.0;
    private double maxWeight;
    private final GameCharacter owner;

    public Inventory(GameCharacter owner){
        this.maxWeight = 25.0;
        this.owner = owner;
    }

    public int getIdxOf(Item i){
        return itemsArray.indexOf(i);
    }

    public boolean addItem(Item i){
        // Returns boolean based on whether item was added to inventory and adds it if it can
        if((currentWeight + i.getWeight() > maxWeight) || !i.isCarryable()){
            return false;
        } else {
            itemsArray.add(i);
            currentWeight += i.getWeight();
            i.pickedUp(owner);
            return true;
        }
    }

    public boolean dropItem(int i){
        if (i >= 0 && i < itemsArray.size()) {
            Item item = itemsArray.get(i);
            itemsArray.remove(i);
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
