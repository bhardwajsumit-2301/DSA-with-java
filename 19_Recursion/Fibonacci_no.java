
import java.util.*;

public class Fibonacci_no {
    public static int fibon(int n){
        if(n == 0 || n==1 )
            return n;

        // int fn = fibon(n-1) + fibon(n-2);
        // System.out.println(fn + " ");
        // return fn;
        
        return fibon(n-1) + fibon(n-2);

    }
    public static void main(String[] args) {
        System.out.println("Enter a number: ");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println(fibon(n));
        // fibon(n);
    }
}
