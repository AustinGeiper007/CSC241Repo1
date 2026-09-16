package myTextGame;

public class Main {
    public static void main(String[] args){
        Room r = new Room("Kitchen", "Theres a stove and 2 cooks");

        System.out.println(r);

        Guard cook1 = new Guard("Jose", "He's short");
        Guard cook2 = new Guard("Andrea", "He's tall");

        System.out.println(cook1.inspectString());
        System.out.println(cook2);

        r.addCharacter(cook1);
        System.out.println(r);

        r.addCharacter(cook2);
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

    }

}
