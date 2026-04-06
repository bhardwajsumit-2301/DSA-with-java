public class Last_occurance {
    public static int occurance(int arr[],int i,int key){
        if(i == arr.length)
            return -1;

        int isFound = occurance(arr, i+1, key);
        if(isFound == -1 && arr[i] ==key){
            return i;
        }

        return isFound;
        
    }
    public static void main(String[] args) {
        int arr[] ={1,2,3,4,5,4,6,2,9,5,4};
        System.out.println(occurance(arr, 0,4));
    }
}
