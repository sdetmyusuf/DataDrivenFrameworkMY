package codilityUtils.oops;

public class ModernMan extends  Human {

    @Override
    public void eatingHabits(){
        System.out.println("omniwores");
    }

    public void lifeStyle() {
        System.out.println("Modern Man is a tech savvy");
    }

    public void lifeStyle(String name) {
        System.out.println("Modern Man is a tech savvy and his name is " + name);
    }



    public static void main(String[] args) {
        Human m = new ModernMan();
        ModernMan mm = new ModernMan();
        m.eatingHabits();
        mm.lifeStyle();
        mm.lifeStyle("Jane");
    }
}
//https://chatgpt.com/c/6ab4e25f-8858-83e8-b79e-6e3e3a0e76d3