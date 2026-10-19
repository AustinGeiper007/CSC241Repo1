package myTextGame;

import java.util.ArrayList;

public class Inventory {
    private final ArrayList<Item> itemsArray = new ArrayList<>();
    private double currentWeight = 0.0;
    private double maxWeight;

    public Inventory(){
        this.maxWeight = 25.0;
    }

    public Inventory(double maxWeight){
        this.maxWeight = maxWeight;
    }

    public void addItem(Item i){
        itemsArray.add(i);
    }
}
