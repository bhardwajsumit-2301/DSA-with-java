import java.util.*;
public class Factorial {
    public static int fact(int n){
        if(n == 0)
            return 1;
        
        int fn = n*fact(n-1);
        return fn;

        // return n*fact(n-1);
    }
    public static void main(String[] args) {
        System.out.print("Enter a number: ");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println(fact(n));
    }
}
