package codilityUtils.oops;

public class SettersGettersTest {

    private  String name;
    private String address;
    private String profession;
    private int age;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getAddress() {
        return address;
    }

    public void setProfession(String profession) {
        this.profession = profession;
    }

    public String getProfession() {
        return profession;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public int getAge() {
        return age;
    }

    public static void main(String[] args) {
        SettersGettersTest obj = new SettersGettersTest();
        obj.setName("John");
        obj.setAddress("123 Street");
        obj.setProfession("Engineer");
        obj.setAge(30);

        System.out.println("Name: " + obj.getName());
        System.out.println("Address: " + obj.getAddress());
        System.out.println("Profession: " + obj.getProfession());
        System.out.println("Age: " + obj.getAge());
    }
}

