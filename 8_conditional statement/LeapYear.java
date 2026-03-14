import java.util.*;
public class LeapYear {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a year: ");
        int a=sc.nextInt();
        if (a%4==0) {
            if (a%100==0) {
                if (a%400==0) {
                    System.out.println("Leap year");
                }
                else {
                    System.out.println("Not leap year");
                }
            }
            else {
                System.out.println("Leap Year");
            }
            
        }
        else 
            System.out.println("not leap year");        
            
        
    }

}