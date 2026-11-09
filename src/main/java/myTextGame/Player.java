package myTextGame;

import java.util.Scanner;

public class Player extends GameCharacter {

    private boolean playing = true;
    private boolean debugging = false;
    private Room start;
    private final int healthMax = 5;
    private int health = healthMax;

    public Player(String name, String description){
        super(name,description);
    }

    private void win(){
        playing = false;
        System.out.println("You win! You escaped the dungeon");
    }

    private void lose(){
        playing = false;
        System.out.println("You have lost");
    }

    private void caught(){
        room.removeCharacter(this);
        start.addCharacter(this);
        health--;
        if(health <= 0){
            lose();
        }
    }

    public void play(Scanner s){
        start = room;

        //<editor-fold desc="Long strings">
        String helpStr = "1. help - outputs menu containing full command list that you can use\n" +
                            "2. look - get a description of the room you are in and its contents\n" +
                            "3-6. north/east/south/west - Go through the door in that direction to the next room\n" +
                            "7. inspect:[itemname/doorname/charactername] - input one of the following to see the details about that item, door or character\n" +
                            "8/9. lock:[doorname]/unlock:[doorname] - locks and unlocks given doors respectively\n" +
                            "10. pickup:[itemname] - pick up the item\n" +
                            "11. drop:[itemname] - drop the item in the room you are in\n" +
                            "12. inventory - prints out your inventory information\n" +
                            "13. exit - quit the game";
        String faultyCmdStr = "Command not recognized: please try again. (Use \"help\" or \"1\" to view command list)";
        String missingArgStr = "The command you are tyring to use requires an argument, which seems to be missing.\nPlease try again...";
        //</editor-fold>

        //Initiate vars
        String cmdInput;
        String cmd;
        String argument;

        System.out.println("ENTER COMMAND (use 'help' for command menu): ");

        while(playing){
            if(room.getName().equalsIgnoreCase("exit")){
                win();
            }
            // Grab next line
            cmdInput = s.nextLine();
            // Resetting things
            cmd = "";
            argument = "";

            if (cmdInput.contains(": ")) {
                int colonIdx = cmdInput.indexOf(':');
                argument = cmdInput.substring(colonIdx+2);
                cmd = cmdInput.substring(0,colonIdx).toLowerCase();
            }  else if(cmdInput.contains(":")){
                int colonIdx = cmdInput.indexOf(':');
                argument = cmdInput.substring(colonIdx+1);
                cmd = cmdInput.substring(0,colonIdx).toLowerCase();
            } else if (cmdInput.contains(" ")) {
                int colonIdx = cmdInput.indexOf(' ');
                argument = cmdInput.substring(colonIdx+1);
                cmd = cmdInput.substring(0,colonIdx).toLowerCase();
            } else {
                cmd = cmdInput.toLowerCase();
            }

            // For testing purposes
            if (debugging) {
                System.out.println("Diagnostic Data: -------------------");
                System.out.println("    + Command: (" + cmd + ")");
                System.out.println("    + Argument: (" + argument + ")");
                System.out.println("------------------------------------\n");
            }

            // MAIN SWITCH OF DOOM
            /* Needs:
             * + help
             * + look
             * + north
             * + east
             * + south
             * + west
             * - inspect (god help us all)
             * + door locking/unlocking
             * + pickup
             * + drop
             * + inventory
             * + exit
             * + catch-all
             */
            switch (cmd){
                case "debug", "0" -> {
                    debugging = true;
                    System.out.println("Debug enabled...");
                }
                case "help", "1" -> {
                    System.out.println(helpStr);
                }
                case "look", "2" -> {
                    System.out.println(room);
                }
                case "north", "n", "3" -> {
                    if(moveRoom('n')){
                        System.out.println("You went North to " + room.getName());
                    } else {
                        System.out.println("There is no room that way...");
                    }
                }
                case "east", "e", "4" -> {
                    if(moveRoom('e')){
                        System.out.println("You went East to " + room.getName());
                    } else {
                        System.out.println("There is no room that way...");
                    }
                }
                case "south", "s", "5" -> {
                    if(moveRoom('s')){
                        System.out.println("You went South to " + room.getName());
                    } else {
                        System.out.println("There is no room that way...");
                    }
                }
                case "west", "w", "6" -> {
                    if(moveRoom('w')){
                        System.out.println("You went West to " + room.getName());
                    } else {
                        System.out.println("There is no room that way...");
                    }
                }
                case "inspect", "7" -> {
                    if(argument.equals(" ") || argument.equals("")){
                        System.out.println(missingArgStr);
                    } else {
                        Inspectable i;
                        if(room.hasItem(argument)){
                            i = room.getItemFromName(argument); //
                        } else if (room.hasCharacter(argument)){
                            i = room.getCharacterFromName(argument);
                        } else if(room.hasDoor(argument)) {
                            i = room.getDoorFromName(argument); //
                        } else {
                            i = null;
                        }
                        if(i != null){
                            if(i.inspect()){
                                caught();
                            }
                        } else {
                            System.out.println("Are you hallucinating? No such item exists");
                        }
                    }
                }
                case "lock", "8" -> {
                    if(argument.equals(" ") || argument.equals("")){
                        System.out.println(missingArgStr);
                    } else {
                        Door d;
                        // Assign d value
                        switch (argument) {
                            case "north", "n"   ->     d = room.getDoor('n');
                            case "east", "e"    ->     d = room.getDoor('e');
                            case "south", "s"   ->     d = room.getDoor('s');
                            case "west", "w"    ->     d = room.getDoor('w');
                            default             ->     d = room.getDoorFromName(argument);
                        }
                        // Check we have a Door there, then if we have a key
                        if(d == null){
                            System.out.println("No such door exists...");
                        } else if(inventory.hasKeyForDoor(d)) {
                            d.lock();
                            System.out.println("The door is now locked...");
                        } else {
                            System.out.println("You do not have the key for this door...");
                        }
                    }
                }
                case "unlock", "9" -> {
                    if(argument.equals(" ") || argument.equals("")){
                        System.out.println(missingArgStr);
                    } else {
                        Door d;
                        // Assign d value
                        switch (argument) {
                            case "north", "n"   ->     d = room.getDoor('n');
                            case "east", "e"    ->     d = room.getDoor('e');
                            case "south", "s"   ->     d = room.getDoor('s');
                            case "west", "w"    ->     d = room.getDoor('w');
                            default             ->     d = room.getDoorFromName(argument);
                        }
                        // Check we have a Door there, then if we have a key
                        if(d == null){
                            System.out.println("No such door exists...");
                        } else if(inventory.hasKeyForDoor(d)) {
                            d.unlock();
                            System.out.println("The door is now locked...");
                        } else {
                            System.out.println("You do not have the key for this door...");
                        }
                    }
                }
                case "pickup", "10" -> {
                    if(argument.equals(" ") || argument.equals("")){
                        System.out.println(missingArgStr);
                    } else {
                        if(room.hasItem(argument)){
                            Item i = room.getItemFromName(argument);
                            if(pickUpItem(i)){
                                System.out.println("You picked up: " + i.toString());
                                System.out.println(inventory);
                            } else {
                                System.out.println("This Item could not be picked up...");
                            }
                        } else {
                            System.out.println("Item does not exist in this Room...");
                        }
                    }
                }
                case "drop", "11" -> {
                    if(argument.equals(" ") || argument.isEmpty()){
                        System.out.println(missingArgStr);
                    } else {
                        if(inventory.hasItem(argument)){
                            Item i = inventory.getItemFromName(argument);
                            if(drop(i)){
                                System.out.println("You dropped: " + i.toString());
                            } else {
                                System.out.println("Item could not be dropped");
                            }
                        } else {
                            System.out.println("You cannot drop this, as you do not have it...");
                        }
                    }
                }
                case "inventory", "i", "12" -> {
                    System.out.println(inventory);
                }
                case "exit", "13" -> {
                    System.out.println("Don't turn out the lights...\n[CONNECTION TERMINATED]");
                    playing = false;
                }
                default -> {
                    System.out.println(faultyCmdStr);
                }
            }

            if(room.getName().equalsIgnoreCase("exit")){
                win();
            }
        }
    }

    public String healthString(){
        int i = 0;
        StringBuilder hStr = new StringBuilder("[");
        while(i<healthMax){
            while(i<health){
                hStr.append("*");
                i++;
            }
            hStr.append("-");
            i++;
        }
        hStr.append("]");
        return hStr.toString();
    }

    @Override
    public String toString(){
        return name + healthString() + ": " + description;
    }

}
