package myTextGame;

public class Player extends GameCharacter {

    public Player(String name, String description){
        super(name,description);
    }

    @Override
    public String toString() {
        return "PlayerName, or better known as You";
    }
}
