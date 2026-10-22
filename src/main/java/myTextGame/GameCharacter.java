package myTextGame;

public abstract class GameCharacter implements Inspectable {
    protected final String name;
    protected final String description;
    protected Room room;
    protected Inventory inventory = new Inventory(this);

    public GameCharacter(String name, String description){
        this.name = name;
        this.description = description;
    }

    public void setRoom(Room room){
        this.room = room;
    }

    public Room getRoom(){
        return room;
    }

    public boolean pickUpItem(Item i){
        return inventory.addItem(i);
    }

    public boolean drop(int idx){
        return inventory.dropItem(idx);
    }

    public boolean drop(Item i){
        int idx = inventory.getIdxOf(i);
        return inventory.dropItem(idx);
    }

    public String inventoryString(){
        return inventory.toString();
    }

    @Override
    public String inspectString() {
        return "";
    }

    @Override
    public String toString() {
        return name + ": " + description;
    }
}
