import java.util.*;

public class gst {
    public static void main(String []args) {
        try(Scanner sc =  new Scanner(System.in)){
            System.out.println("Enter the price of pencil");
            float a = sc.nextFloat();
            System.out.println("Enter the price of pen");
            float  b= sc.nextFloat();
            System.out.println("Enter the price of eraser:");
            float c = sc.nextFloat();

            float d = (float)((a + b + c)*0.18);
            float total = (a + b + c +d);

            System.out.println(total);
        }

        

    }
    
}
