package myTextGame;

public abstract class Character {
    protected final String name;
    protected final String description;
    protected Room room;

    public Character(String name, String description){
        this.name = name;
        this.description = description;
    }

    public void setRoom(Room room){
        this.room = room;
    }

    @Override
    public abstract String toString();

}
