public class Inheritance {
    public static void main(String[] args) {

        Fish shark = new Fish();
        shark.eat();
    }
}



//child(Derived) class
class Fish extends Animal{
    int fins;

    void swin(){
        System.out.println("Swin in waters");
    }
}