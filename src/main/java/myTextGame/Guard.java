package myTextGame;

public class Guard extends NPC {

    private boolean busy;

    public Guard(String name, String description, boolean busy){
        super(name, description);
        this.busy = busy;
    }
}
