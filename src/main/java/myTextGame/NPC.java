package myTextGame;

public abstract class NPC extends GameCharacter {

    private final boolean busy;

    /**
     * Abstract Subclass of GameCharacter for Non-Player Characters
     * @param name String representing the name of the NPC as seen by the player
     * @param description String representing the description of the NPC as seen by the player
     * @param busy Boolean indicating whether or not the NPC is preoccupied
     */
    public NPC(String name, String description, boolean busy){
        super(name, description);
        this.busy = busy;
    }

    @Override
    public String toString(){
        if(busy){
            return super.toString() + "[BUSY]";
        } else {
            return super.toString() + " [NOT BUSY]";
        }
    }

}
