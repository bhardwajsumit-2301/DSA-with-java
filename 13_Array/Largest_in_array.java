public class Largest_in_array {
    public static int largestnum(int number[]) {
        int largest = Integer.MIN_VALUE;
        int smallest = Integer.MAX_VALUE;
        for(int i=0;i<number.length;i++){
            if(number[i] > largest){
                largest= number[i];
            }
            if(smallest >  number[i]){
                smallest= number[i];
            }
        }
        System.out.println("The smallest no is : " + smallest);
        return largest;

    }
    public static void main(String[] args) {
        int number[] = {1, 2, 5, 7, 4, 3, 8, 33};
        System.out.println("The largest no is : " + largestnum(number));
        
        
    }
}
