
public class Binary_search {
    public static int binary(int number[] , int key){
        int start = 0, end = number.length-1;
        while( start <= end){
            int mid = (start + end) / 2;
            if(number[mid] == key){
                return mid;
            }
            if(number[mid] < key){   // right
                start = mid + 1;
            }
            else { // left
                end = mid -1;
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        int number[] = {2,4,5,8,12,15,17};
        int key = 12;

        System.out.println("index foe key is :" + binary(number , key));
    }
}
