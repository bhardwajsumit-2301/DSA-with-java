import java.util.*;

public class Printno {
    public static void main(String args []) {
        Scanner sc = new Scanner(System.in);
        int num = 1;
        System.out.println("Enter a number: ");
        int a = sc.nextInt();
        while(num <= a) {
            System.out.print(num + " ");
            num++;
        }

    }
}