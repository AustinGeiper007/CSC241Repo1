package myTextGame;

import javax.xml.parsers.SAXParserFactory;
import java.util.Scanner;

public class Main {
    static void main(){
        Scanner sc = new Scanner(System.in);
        DungeonParser parser = new DungeonParser();

        System.out.println("Enter a file name: ");
        String fileName = sc.nextLine();
        System.out.println("File name: " + fileName + "\n");

        SAXParserFactory spf = SAXParserFactory.newInstance();
        try {
            spf.newSAXParser().parse(fileName, parser);
        } catch (Exception e) {
            e.printStackTrace();
        }

        System.out.println("Enter name: ");
        String pName = sc.nextLine();
        System.out.println("Player name: " + pName + "\n");

        Player p = parser.getPlayer();
        p.rename(pName);

        p.play(sc);
    }

}
