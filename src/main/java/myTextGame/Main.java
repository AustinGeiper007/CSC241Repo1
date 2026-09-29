package myTextGame;

import javax.xml.parsers.SAXParserFactory;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    static void main(){
        Scanner sc = new Scanner(System.in);
        DungeonParser parser = new DungeonParser();

        System.out.println("Enter a file name: ");
        String fileName = sc.nextLine();
        System.out.println("File name: " + fileName);

        SAXParserFactory spf = SAXParserFactory.newInstance();
        try {
            spf.newSAXParser().parse(fileName, parser);
        } catch (Exception e) {
            e.printStackTrace();
        }

        ArrayList<Room> roomArray = parser.returnRoomArray();
        while(true){
            System.out.println("Enter a room name (or EXIT): ");
            String roomName = sc.nextLine();
            if(roomName.equals("EXIT")){
                break;
            }

            Room targetRoom = null;
            for(Room r : roomArray){
                if(r.getName().equals(roomName)){
                    targetRoom = r;
                    break;
                }
            }

            if(targetRoom != null){
                System.out.println(targetRoom);
            } else {
                System.out.println("No such room exists");
            }
        }



        // Test code before the age of the parser file
        /*
        Room r = new Room("Kitchen", "Theres a stove and 2 cooks");

        System.out.println(r);

        Maid cook1 = new Maid("Jose", "He's short");
        Maid cook2 = new Maid("Andrea", "He's tall");
        Guard soldier1 = new Guard("Charlotte", "She has a broadsword");
        Guard soldier2 = new Guard("Natasha", "She has a pistol");

        System.out.println(cook1);
        System.out.println(cook2);

        System.out.println(soldier1);
        System.out.println(soldier2);

        r.addCharacter(cook1);
        System.out.println(r);

        r.addCharacter(cook2);
        System.out.println(r);

        r.addCharacter(soldier1);
        System.out.println(r);

        r.addCharacter(soldier2);
        System.out.println(r);

        Door d1 = new Door();
        Door d2 = new Door(true);
        Door d3 = new Door(false);

        r.setDoor(d1, 'n');
        System.out.println(r);

        r.setDoor(d2, 'e');
        System.out.println(r);

        r.setDoor(d3, 's');
        System.out.println(r);

        d1.lock();
        d2.unlock();
        d3.toggleLock();
        System.out.println(r);

        Item bobbin = new Item("Bobbin", "Random bobbin. It's of little to no value", 0.1, true, false);
        System.out.println(bobbin);

        Key key1 = new Key("Rusty Key", "A old key conjured of nothing", "The key to that one door that doesn't exist", 0.0, false);
        System.out.println(key1);

        Player p1 = new Player();
        System.out.println(p1);
        */
    }

}
