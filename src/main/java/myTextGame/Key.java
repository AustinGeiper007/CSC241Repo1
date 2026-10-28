package myTextGame;

public class Key extends Item{
    private final String doorString;

    /**
     * Subclass of Item. Used to unlock doors
     * @param name String representing name of the Key as seen by the player
     * @param description String representing description of the Key as seen by the player
     * @param doorString String representing the Door it should unlock (must match Doors name exactly)
     * @param weight Double representing the weight of the Key in the player inventory
     * @param hidden Boolean indicating whether the key needs to be inspected to be found
     */
    public Key(String name, String description, String doorString, double weight, boolean hidden){
        super(name, description, weight, true, hidden);
        this.doorString = doorString;
    }

    /**
     * Getter for the doorString for the key; Matches the name of the Door it unlocks
     * @return String value of doorString
     */
    public String getDoorString(){
        return doorString;
    }

    @Override
    public String toString(){
        return super.toString() + "\n      Unlocks: " + doorString;
    }
}
