package myTextGame;

public class Item {
    protected String name;
    protected String description;
    protected double weight;
    protected boolean carryable;
    protected boolean hidden;

    public Item(String name, String description, double weight, boolean carryable, boolean hidden){
        this.name = name;
        this.description = description;
        this.weight = weight;
        this.carryable = carryable;
        this.hidden = hidden;
    }

    @Override
    public String toString(){
        return name + ": \n   " + description + "\n   Weight: " + weight;
    }
}
