package myTextGame;

public class InventoryTester {

    static void main(String[] args){
        Guard mrTesterson = new Guard("Mr. Testerson", "testy mctestface", false);
        Room chamber1 = new Room("Chamber 1", "ASEC Test Chamber 1");

        chamber1.addCharacter(mrTesterson);
        System.out.println(chamber1);

        Item a = new Item("Pencil", "It writes", 1.0, true, false);
        chamber1.addItem(a);

        Item b = new Item("Desk", "Table thingy", 1000000.0, false, false);
        chamber1.addItem(b);

        Item c = new Item("Air", "Balloon", 0.0, true, false);
        chamber1.addItem(c);

        Item d = new Item("Bowling Ball", "Heavy", 24.0, true, false);
        chamber1.addItem(d);

        Item e = new Item("Feather", "Just enough", 0.1, true, false);
        chamber1.addItem(e);

        System.out.println(chamber1);

        if(!mrTesterson.pickUpItem(a)){
            System.out.println("Item could not be picked up");
        }
        System.out.println(mrTesterson.inventoryString());

        if(!mrTesterson.pickUpItem(b)){
            System.out.println("Item could not be picked up");
        };
        System.out.println(mrTesterson.inventoryString());

        if(!mrTesterson.pickUpItem(c)){
            System.out.println("Item could not be picked up");
        };
        System.out.println(mrTesterson.inventoryString());

        if(!mrTesterson.pickUpItem(d)){
            System.out.println("Item could not be picked up");
        };
        System.out.println(mrTesterson.inventoryString());

        if(!mrTesterson.pickUpItem(e)){
            System.out.println("Item could not be picked up");
        };
        System.out.println(mrTesterson.inventoryString());

        System.out.println(chamber1);

        mrTesterson.drop(a);

        System.out.println(mrTesterson.inventoryString());
        System.out.println(chamber1);

    }

}
