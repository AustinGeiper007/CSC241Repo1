package myTextGame;

import java.util.ArrayList;

public class Inventory {
    private final ArrayList<Item> itemsArray = new ArrayList<>();
    private double currentWeight;
    private double maxWeight;
    private Character owner;

    public Inventory(Character owner){
        this.currentWeight = 0.0;
        this.maxWeight = 25.0;
        this.owner = owner;
    }

    public Inventory(Character owner, double maxWeight){
        this.currentWeight = 0.0;
        this.maxWeight = maxWeight;
        this.owner = owner;
    }
}
