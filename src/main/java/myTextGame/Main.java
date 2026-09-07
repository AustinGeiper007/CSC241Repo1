package myTextGame;

public class Main {
    public static void main(String[] args){
        Room r = new Room("Kitchen", "Theres a stove and 2 cooks");

        System.out.println(r);

        Guard cook1 = new Guard("Jose", "He's short");
        Guard cook2 = new Guard("Andrea", "He's tall");

        System.out.println(cook1.inspectString());
        System.out.println(cook2);

        r.addGuard(cook1);
        System.out.println(r);

        r.addGuard(cook2);
        System.out.println(r);

    }

}
