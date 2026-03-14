import java.util.*;
public class area_square {
    public static void main(String[] args) {
        try(Scanner sc = new Scanner(System.in)) {
            System.out.println("Enter a side of square:");
            int a = sc.nextInt();

            System.out.println("Area of square:");
            int area = a *a;
            System.out.println(area);

        }
    }
}
