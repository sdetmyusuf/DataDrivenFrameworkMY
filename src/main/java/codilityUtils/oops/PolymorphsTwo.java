package codilityUtils.oops;

public class PolymorphsTwo {

    public String nameRerturner(String name) {
        return name;
    }

    public  String sirNameReturner(String name) {
        return name;

    }

    public static void main(String[] args) {

        String name  = null;
        PolymorphsTwo p = new PolymorphsTwo();
        name = p.nameRerturner("Ray");
        System.out.println(name);
        name = p.sirNameReturner("Ray");
        System.out.println(name);
    }

}
