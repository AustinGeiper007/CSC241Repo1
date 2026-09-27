package myTextGame;

public class Item implements Inspectable {
    protected final String name;
    protected final String description;
    protected final double weight;
    protected final boolean carryable;
    protected boolean hidden;
    protected Room room;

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

    @Override
    public String inspectString() {
        return "";
    }

    @Override
    public String toString(){
        return name + ": \n   " + description + "\n   Weight: " + weight + "\n   Can be carried: " + carryable;
    }
}
