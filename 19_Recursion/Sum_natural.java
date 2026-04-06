import java.util.Scanner;

public class Sum_natural {
    public static int sum(int n){
        if(n == 1)
            return 1;
        
        int fn = n+sum(n-1);
        return fn;

        // return n*fact(n-1);
    }
    public static void main(String[] args) {
        System.out.print("Enter a number: ");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println(sum(n));
    }
}
