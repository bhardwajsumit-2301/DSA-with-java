import java.util.*;

public class No_incereasing_order {
    public static void increasing(int n){
        
        if(n == 0)    // base case
            return;
        increasing(n-1);
        System.out.print(n +" ");
        
    }
    public static void main(String[] args) {
        System.out.print("Enter a number: ");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        increasing(n);
    }
}
