package myTextGame;

public abstract class NPC extends GameCharacter {

    public NPC(String name, String description){
        super(name, description);
    }

    @Override
    public String toString() {
        return name + ": " + description;
    }
}
