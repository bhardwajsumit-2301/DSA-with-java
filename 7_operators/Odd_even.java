import java.util.*;
public class Odd_even {
    public static void main(String[] args){
        try (Scanner sc = new Scanner(System.in)) {
            int n = sc.nextInt();

            if(n%2==0){
                System.out.println("Number is even");
            }
            else {
                System.out.println("Number is odd");
            }
        }
    }
}
