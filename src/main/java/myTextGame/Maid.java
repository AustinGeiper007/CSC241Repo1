package myTextGame;

public class Maid extends NPC{

    private boolean busy;

    public Maid(String name, String description, boolean busy){
        super(name, description);
        this.busy = busy;
    }
}
