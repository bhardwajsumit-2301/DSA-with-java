import java.util.Scanner;

public class Sumof_naturalno {
    public static void main(String args []) {
        Scanner sc = new Scanner(System.in);
        int num = 1;
        System.out.println("Enter a number: ");
        int a = sc.nextInt();
        int b =0;
        while(num <= a) {
            //b +=num;
            b = b + num;
            num++;
        }
        System.out.print(b);
    }
}
