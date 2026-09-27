package myTextGame;

public abstract class NPC extends GameCharacter {

    private boolean busy;

    public NPC(String name, String description, boolean busy){
        super(name, description);
        this.busy = busy;
    }

    @Override
    public String toString() {
        return name + ": " + description;
    }
}
