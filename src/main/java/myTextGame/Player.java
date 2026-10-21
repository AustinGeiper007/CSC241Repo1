package myTextGame;

import java.util.Scanner;

public class Player extends GameCharacter {

    private boolean playing = true;

    public Player(String name, String description){
        super(name,description);
    }

    public void play(Scanner s){
        String helpString = "";
        while(playing){
            // Grab next line
            String cmd = s.nextLine();

            // MAIN SWITCH OF DOOM
            /* Needs:
             * - help
             * - look
             * - Movement (NESW)
             * - Inspect (god help us all)
             * - Door locking/unlocking
             * - Pickup
             * - Drop
             * + Exit
             */
            switch (cmd){
                case "help", "1" -> {

                }
                case "exit" -> {
                    playing = false;
                }
            }
        }
    }

}
