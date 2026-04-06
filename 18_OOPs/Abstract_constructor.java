public class Abstract_constructor {
    public static void main(String[] args) {
        Mustang myHorse = new Mustang();
    }
}

abstract  class Animal{
    Animal(){
        System.out.println("Animal constructor is called......");
    }

    void eat(){
        System.out.println("Eat");
    }

    abstract void Walk();
}

class Horse extends Animal{
    Horse(){
        System.out.println("Horse constructor is called......");
    }
    
    void Walk(){
        System.out.println("Walk on 4 Legs");
    }
}

class Mustang extends Horse{

    Mustang() {
        System.out.println("Mustang constructor is called....");
    }
    
}