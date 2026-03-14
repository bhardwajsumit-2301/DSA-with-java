public class Insertion_sort {
    public static void sorting(int arr[]){
        for(int i=1;i < arr.length; i++) {
            int curr =arr[i];
            int prev = i-1;
            // finding out the correct position
            while(prev >=0 && arr[prev] > curr){
                arr[prev+1] = arr[prev];
                prev--;
            }
            arr[prev+1] = curr;
            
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
