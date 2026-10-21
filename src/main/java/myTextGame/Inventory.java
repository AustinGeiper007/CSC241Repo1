package myTextGame;

import java.util.ArrayList;

public class Inventory {
    private final ArrayList<Item> itemsArray = new ArrayList<>();
    private double currentWeight = 0.0;
    private double maxWeight;
    private GameCharacter owner;

    public Inventory(GameCharacter owner){
        this.maxWeight = 25.0;
        this.owner = owner;
    }

    public Inventory(GameCharacter owner, double maxWeight){
        this.maxWeight = maxWeight;
        this.owner = owner;
    }

    public boolean addItem(Item i){
        // Returns boolean based on whether item was added to inventory and adds it if it can
        if(currentWeight + i.getWeight() > maxWeight){
            return false;
        } else {
            itemsArray.add(i);
            currentWeight += i.getWeight();
            return true;
        }
    }
}
