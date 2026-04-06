public class Multi_level_Inheritance {
        public static void main(String[] args) {
        Dog dobby = new Dog();
        dobby.eat();
        dobby.legs = 4;
        System.out.println(dobby.legs);

  
    }
}

//Parents(Base) class
class Animal {
    String color;  //properties 

    void eat(){  
        System.out.println("Eats");
    }

    void breath(){
        System.out.println("Breaths");
    }
}
class Mammal extends Animal {
    int legs;
}

class Dog extends Mammal{
    String bread;
}