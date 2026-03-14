import java.util.*;

public class Input {
    public static void main(String args[]) {
        try (Scanner s = new Scanner(System.in)) {
        //String input =  s.next();      // Reads the next word (token) from input
        //System.out.println(input);

        //String name = s.nextLine();
        //System.out.println(name);

        //int number = s.nextInt();
        //System.out.println(number);

        float price = s.nextFloat();
        System.out.println(price);
        }

    }
}
/* import java.util.*;
public class Input {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in); // Create Scanner object to read input
        String input =  sc.next();            // Reads the next word (token) from input
        System.out.println(input);           // Prints the input
        //sc.close();

    }
}*/