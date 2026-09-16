package myTextGame;

public class Player extends GameCharacter {

    public Player(){
        super("PlayerName", "You, the player behind this keyboard");
    }

    @Override
    public String toString() {
        return "PlayerName, or better known as You";
    }
}
