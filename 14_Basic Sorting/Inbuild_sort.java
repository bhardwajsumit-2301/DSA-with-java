import java.util.Arrays;
public class Inbuild_sort {
    public static void main(String[] args) {
        int arr[] = {2,7,3,9,5};
        //Arrays.sort(arr);    // sorting
        Arrays.sort(arr,0,3);
        for(int i =0;i< arr.length;i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
