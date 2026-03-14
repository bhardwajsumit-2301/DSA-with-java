import java.util.*;
public class Largest_3no {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a =5,b=11,c=34;
        if(a>b){
            if(a>c){
                System.out.println("a is largest of 3");
            }
            else{
                System.out.println("c is largest of 3");
            }
        }
        else {
            if(b>c){
                System.out.println("b is largest of 3");
            }
            else {
                System.out.println(" c is largest of 3");
            }
        }
    }
}
