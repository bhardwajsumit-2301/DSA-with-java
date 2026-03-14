import java.util.*;
public class Palindrome{
    public static void words(String str){
    int n = str.length();
    for(int i=0; i<n/2;i++){
        if(str.charAt(i)!=str.charAt(n-1-i)){
            System.out.println("not a palindrome");
            return;
        }
    }
    System.out.println("Palindrome");
}
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String word = sc.next();
        
        words(word);
    }
}