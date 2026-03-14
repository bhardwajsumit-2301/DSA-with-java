// import java.util.*;

// public class Max_subarray_sum {
//         public static void subarrays(int number[]){
//             int currSum =0;
//         int maxSum=Integer.MAX_VALUE;

//         for(int i=0;i< number.length; i++){ // start =i
            
//             for(int j=i;j< number.length; j++){  // end = j
//                 currSum =0;
//                 for(int k=i; k<=j; k++){  // print
//                     currSum += number[k];
//                 }
                
//                 System.out.println(currSum);
//                 if(maxSum < currSum ) {
//                     maxSum = currSum;
//                 }
//             }
//         }
//         System.out.println("Max Sum: " + maxSum); 
//     }
//     public static void main(String[] args) {
//         int number[] = {1,3,5,7,9};
//         subarrays(number);
//     }
// }
import java.util.*;

public class Max_subarray_sum {
    public static void subarrays(int number[]) {
        int currSum = 0;
        int maxSum = Integer.MIN_VALUE; // FIXED here ✅

        for (int i = 0; i < number.length; i++) { // start = i
            for (int j = i; j < number.length; j++) {  // end = j
                currSum = 0;
                for (int k = i; k <= j; k++) {  // sum of subarray
                    currSum += number[k];
                }
                
                System.out.println("Subarray Sum = " + currSum);
                
                if (maxSum < currSum) {
                    maxSum = currSum;
                }
            }
        }
        System.out.println("Max Sum: " + maxSum);
    }

    public static void main(String[] args) {
        int number[] = {1, 3, 5, 7, 9};
        subarrays(number);
    }
}
