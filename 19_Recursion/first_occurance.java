public class first_occurance {
    public static int occurance(int arr[],int i,int key){
        if(i == arr.length)
            return -1;
        if(arr[i] == key)
            return i;
        int occ = occurance(arr, i+1, key);
        return occ;
    }
    public static void main(String[] args) {
        int arr[] ={1,2,3,4,5,4,6,2,9,5,4};
        System.out.println(occurance(arr, 0,9));
    }
}
