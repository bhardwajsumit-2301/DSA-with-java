import java.util.*;
public class Reverse_an_Array {

    public static void reverse(int number[]) {
        int temp, n=number.length;
        for(int i =0;i<n/2 ;i++) { // swap
            temp = number[i];
            number[i] = number[n-1-i];
            number[n-1-i] = temp;
        }
    }
    public static void main(String[] args) {
        int number[]={3,5,7,8,9};
        reverse(number);
        for(int i =0; i<number.length;i++) {
            System.out.print(number[i] +" ");
        }

    }
}


// public class Reverse_an_Array {

//     public static void reverse(int number[]) {
//         int first =0,last = number.length-1;
//         while(first < last) { // swap
//             int temp = number[last];
//             number[last] = number[first];
//             number[first] = temp;
//         }
//     }
//     public static void main(String[] args) {
//         int number[]={3,5,7,8,9};
//         reverse(number);
//         for(int i =0; i<number.length;i++) {
//             System.out.print(number[i] +" ");
//         }

//     }
// }