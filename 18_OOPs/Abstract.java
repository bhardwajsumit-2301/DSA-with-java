public class Abstract {
    public static void main(String[] args) {
        Horse h = new Horse();
        h.eat();
        h.Walk();

        Chicken c = new Chicken();
        c.eat();
        c.Walk();

        System.out.println(h.color);
    }
}

abstract  class Animal{
    String color;

    Animal(){
        color = "Brown";
    }

    void eat(){
        System.out.println("Eat");
    }

    abstract void Walk();
}

class Horse extends Animal{

    void Changecolor() {
        color = "Dark brown";
    }
    void Walk(){
        System.out.println("Walk on 4 Legs");
    }
}

class Chicken extends Animal{
    void Changecolor() {
        color = "White";
    }
    void Walk(){
        System.out.println("Walk on 2 Legs");
    }
}