public class selsction_sort {
    public static void sorting(int arr[]){
        for(int i =0;i < arr.length-1; i++) {
            int minPos = i;
            for(int j =i+1;j< arr.length;j++){ // comparing with other element
                if(arr[minPos] > arr[j]){
                    minPos=j;
                }
            }
            // swap
            int temp = arr[minPos];
            arr[minPos]= arr[i];
            arr[i] = temp;
        }
    }
        public static void printArr(int arr[]) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

        public static void main(String args[]) {
        int arr[] = {2, 4, 6, 8, 1};
        sorting(arr);
        printArr(arr);
    }
}
