package myTextGame;

public class Key extends Item{
    private final String doorString;

    public Key(String name, String description, String doorString, double weight, boolean hidden){
        super(name, description, weight, true, hidden);
        this.doorString = doorString;
    }

    @Override
    public String toString(){
        return super.toString() + "\n      Unlocks: " + doorString;
    }
}
