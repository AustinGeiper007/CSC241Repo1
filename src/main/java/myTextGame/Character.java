package myTextGame;

public abstract class Character {
    private String name;
    private String description;
    private Room room;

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
