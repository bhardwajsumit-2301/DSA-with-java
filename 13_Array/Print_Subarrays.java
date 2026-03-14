public class Print_Subarrays {
    public static void subarrays(int number[]){
        int ts = 0;
        for(int i=0;i< number.length; i++){ // start =i
            for(int j=i;j< number.length; j++){  // end = j
                for(int k=i; k<=j; k++){  // print
                    System.out.print(number[k] +" ");
                }
                ts++;
                System.out.println();
            }
            System.out.println();
        }
        System.out.println("total subarrays: " + ts); 
    }
    public static void main(String[] args) {
        int number[] = {1,3,5,7,9};
        subarrays(number);
    }
}
