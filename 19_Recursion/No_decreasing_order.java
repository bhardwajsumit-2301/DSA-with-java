import java.util.Scanner;

public class No_decreasing_order {
    public static int decreading(int n){
        if(n==0)    // base case
            return 0;
        System.out.print(n +" ");
        return decreading(n-1);
    }
    public static void main(String[] args) {
        System.out.print("Enter a number: ");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        decreading(n);
    }
}
