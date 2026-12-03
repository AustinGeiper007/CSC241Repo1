package myTextGame;

import javax.xml.parsers.SAXParserFactory;
import java.util.Scanner;

public class Main {
    static void main(){
        Scanner sc = new Scanner(System.in);
        DungeonParser parser = new DungeonParser();

        System.out.println("Please select a file: ");
        System.out.println("1. Dungeon 1 (Short)");
        System.out.println("2. Dungeon 2 (Long)");
        System.out.println("3. AsyncDoorsDemo (The doors can disappear behind you)");
        System.out.println("Enter a file name or number from above: ");
        String fileName = "src/main/java/myTextGame/dungeons/";
        switch (sc.nextLine()){
            case ("1") -> fileName += "exDungeon1.xml";
            case ("2") -> fileName += "exDungeon2.xml";
            case ("3") -> fileName += "asyncDoorsDemo.xml";
            default -> fileName += sc.nextLine();
        }
        System.out.println("File name: " + fileName + "\n");

        SAXParserFactory spf = SAXParserFactory.newInstance();
        try {
            spf.newSAXParser().parse(fileName, parser);
        } catch (Exception e) {
            e.printStackTrace();
        }

        Player p = parser.getPlayer();

        System.out.println("Enter name: ");
        String pName = sc.nextLine();
        p.rename(pName);
        System.out.println("Player name: " + p.getName() + "\n");

        p.play(sc, parser);
    }

}
