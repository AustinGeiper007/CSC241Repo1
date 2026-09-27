package myTextGame;

public abstract class GameCharacter implements Inspectable {
    protected final String name;
    protected final String description;
    protected Room room;

    public GameCharacter(String name, String description){
        this.name = name;
        this.description = description;
    }

    public void setRoom(Room room){
        this.room = room;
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
