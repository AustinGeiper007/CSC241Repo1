package assignment1;

public class Main {
    public static void main(String[] args){
        Room r = new Room("Kitchen", "Theres a stove ig?");

        System.out.println(r);

        Guard g1 = new Guard("Jose", "He's short");
        Guard g2 = new Guard("Andrea", "He's tall");

        System.out.println(g1.inspectString());
        System.out.println(g2);

        r.addGuard(g1);
        System.out.println(r);

        r.addGuard(g2);
        System.out.println(r);

    }

}
