package assignment1;

public class Guard {
    private final String name;
    private final String description;
    private Room room;

    public Guard(String name, String description){
        this.name=name;
        this.description=description;
    }

    @Override
    public String toString(){
        return name + ": " + description + ". Is in " + room;
    }

    public String inspectString(){
        return name + ": " + description + ". Is in " + room;
    }

    public void setRoom(Room r){
        room = r;
    }
}
