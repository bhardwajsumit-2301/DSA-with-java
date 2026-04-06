public class Constructor {
    public static void main(String[] args) {
        // Student s1 = new Student("Sumit");
        // System.out.println(s1.name);

        Student s1 = new Student();
        Student s2 = new Student("Sumit");
        Student s3 = new Student(255);
    }
}
class Student {
    String name;
    int roll;

    // Student(String name) {   // defining constructor
    //     this.name=name;
    // }

    Student() {    // Non parameterized
        System.out.println("Constructor is called...");
    }

    Student(String name){//  parameterized
        this.name=name;
    }

    Student(int roll) {
        this.roll = roll;
    }
}