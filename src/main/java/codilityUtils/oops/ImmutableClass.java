package codilityUtils.oops;

public final class ImmutableClass {

    private final String name;
    private final int age;
    private final String address;

    public ImmutableClass(String name, int age, String address) {
        this.name = name;
        this.age = age;
        this.address = address;
    }

    public static void main(String[] args) {
        ImmutableClass obj = new ImmutableClass("John", 25, "123 Street");
        System.out.println("Name: " + obj.name);
        System.out.println("Age: " + obj.age);
        System.out.println("Address: " + obj.address);
    }
}
