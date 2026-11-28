package myTextGame;

import java.util.Scanner;

public class Player extends GameCharacter {

    private boolean playing = true;
    private boolean debugging = false;
    private Room start;
    private final int healthMax = 5;
    private int health = healthMax;

    //<editor-fold desc="Long strings">
    String helpStr = """
                1. help - outputs menu containing full command list that you can use
                2. look - get a description of the room you are in and its contents
                3-6. north/east/south/west - Go through the door in that direction to the next room
                7. inspect:[itemname/doorname/charactername] - input one of the following to see the details about that item, door or character
                8/9. lock:[doorname]/unlock:[doorname] - locks and unlocks given doors respectively
                10. pickup:[itemname] - pick up the item
                11. drop:[itemname] - drop the item in the room you are in
                12. inventory - prints out your inventory information
                13. exit - quit the game""";
    String faultyCmdStr = "Command not recognized: please try again. (Use \"help\" or \"1\" to view command list)";
    String missingArgStr = "The command you are tyring to use requires an argument, which seems to be missing.\nPlease try again...";
    //</editor-fold>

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

    public void playCommand(String cmd, String argument){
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
            case "debug", "0" -> cmd0();
            case "help", "1" -> cmd1();
            case "look", "2" -> cmd2();
            case "north", "n", "3" -> cmd3();
            case "east", "e", "4" -> cmd4();
            case "south", "s", "5" -> cmd5();
            case "west", "w", "6" -> cmd6();
            case "inspect", "7" -> {
                if(argument.equals(" ") || argument.isEmpty()){
                    System.out.println(missingArgStr);
                } else {
                    cmd7(argument);
                }
            }
            case "lock", "8" -> {
                if(argument.equals(" ") || argument.isEmpty()){
                    System.out.println(missingArgStr);
                } else {
                    cmd8(argument);
                }
            }
            case "unlock", "9" -> {
                if(argument.equals(" ") || argument.isEmpty()){
                    System.out.println(missingArgStr);
                } else {
                    cmd9(argument);
                }
            }
            case "pickup", "10" -> {
                if(argument.equals(" ") || argument.isEmpty()){
                    System.out.println(missingArgStr);
                } else {
                    cmd10(argument);
                }
            }
            case "drop", "11" -> {
                if(argument.equals(" ") || argument.isEmpty()){
                    System.out.println(missingArgStr);
                } else {
                    cmd11(argument);
                }
            }
            case "inventory", "i", "12" -> cmd12();
            case "exit", "13" -> cmd13();
            default -> System.out.println(faultyCmdStr);
        }

        if(room.getName().equalsIgnoreCase("exit")){
            win();
        }
    }

    // Eventually I plan to move the bulk of the below method into the Main class, because that's where it belongs
    public void play(Scanner s){
        start = room;

        //Initiate vars
        String cmdInput;
        String cmd;
        String argument;

        System.out.println("You wake up somewhere unfamiliar to you, how about we try and get home?");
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

            cmd = cmd.trim();
            argument = argument.trim();

            playCommand(cmd, argument);
        }
    }

    // Debugging
    private void cmd0(){
        debugging = true;
        System.out.println("Debug enabled...");
    }

    // Help
    private void cmd1(){
        System.out.println(helpStr);
    }

    // Look
    private void cmd2(){
        System.out.println(room);
    }

    // North
    private void cmd3(){
        if(moveRoom('n')){
            System.out.println("You went North to " + room.getName());
        } else {
            System.out.println("There is no room that way...");
        }
    }

    // East
    private void cmd4(){
        if(moveRoom('e')){
            System.out.println("You went East to " + room.getName());
        } else {
            System.out.println("There is no room that way...");
        }
    }

    // South
    private void cmd5(){
        if(moveRoom('s')){
            System.out.println("You went South to " + room.getName());
        } else {
            System.out.println("There is no room that way...");
        }
    }

    // West
    private void cmd6(){
        if(moveRoom('w')){
            System.out.println("You went West to " + room.getName());
        } else {
            System.out.println("There is no room that way...");
        }
    }

    // Inspect
    private void cmd7(String arg){
        Inspectable i;
        if(room.hasItem(arg)){
            i = room.getItemFromName(arg);
        } else if (room.hasCharacter(arg)){
            i = room.getCharacterFromName(arg);
        } else if(room.hasDoor(arg)) {
            i = room.getDoorFromName(arg);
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

    // Lock
    private void cmd8(String arg){
        Door d;
        // Assign d value
        switch (arg) {
            case "north", "n"   ->     d = room.getDoor('n');
            case "east", "e"    ->     d = room.getDoor('e');
            case "south", "s"   ->     d = room.getDoor('s');
            case "west", "w"    ->     d = room.getDoor('w');
            default             ->     d = room.getDoorFromName(arg);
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

    // Unlock
    private void cmd9(String arg){
        Door d;
        // Assign d value
        switch (arg) {
            case "north", "n"   ->     d = room.getDoor('n');
            case "east", "e"    ->     d = room.getDoor('e');
            case "south", "s"   ->     d = room.getDoor('s');
            case "west", "w"    ->     d = room.getDoor('w');
            default             ->     d = room.getDoorFromName(arg);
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

    // Pick-up
    private void cmd10(String arg){
        if(room.hasItem(arg)){
            Item i = room.getItemFromName(arg);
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

    // Drop
    private void cmd11(String arg){
        if(inventory.hasItem(arg)){
            Item i = inventory.getItemFromName(arg);
            if(drop(i)){
                System.out.println("You dropped: " + i.toString());
            } else {
                System.out.println("Item could not be dropped");
            }
        } else {
            System.out.println("You cannot drop this, as you do not have it...");
        }
    }

    // Inventory
    private void cmd12(){
        System.out.println(inventory);
    }

    // Exit
    private void cmd13(){
        System.out.println("Don't turn out the lights...\n[CONNECTION TERMINATED]");
        playing = false;
    }

    public String healthString(){
        int i = 0;
        StringBuilder hStr = new StringBuilder("[");
        while(i < healthMax){
            if(i < health){
                hStr.append("*");
            } else {
                hStr.append("-");
            }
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
