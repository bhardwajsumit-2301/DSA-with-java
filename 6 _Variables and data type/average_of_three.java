import java.util.*;
public class average_of_three {
    public static void main(String args[]) {
        try(Scanner sc = new Scanner(System.in)) {
            System.out.println("Enter a number");
            int a = sc.nextInt();
            int b = sc.nextInt();
            int c = sc.nextInt();

            int average = (a + b + c)/3;
            System.out.println(average);

        }
        
    }
    
}
