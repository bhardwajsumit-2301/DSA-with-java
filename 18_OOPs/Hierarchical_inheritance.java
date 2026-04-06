



public class Hierarchical_inheritance {
    public static void main(String[] args) {
        Mammal dog = new Mammal();
        dog.walk();
        
        Fish shark = new Fish();
        shark.swim();

        Bird Peacock = new Bird();
        Peacock.fly();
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
    void walk(){
        System.out.println("Walks");
    }
}
class Fish extends Animal {
    void swim(){
        System.out.println("swim");
    }
}
class Bird extends Animal {
    void fly(){
        System.out.println("fly");
    }
}



