
public class LinearSearch {
    public static int linear(int number[], int key) {
        for (int i = 0; i < number.length; i++) {
            if (number[i] == key) {
                System.out.println("The index of " + key + " is " + i);
                return i;   // return index if found
            }
        }
        System.out.println("Key is not found");
        return -1; // return -1 if not found
    }

    public static void main(String args[]) {
        int number[] = {1, 2, 5, 7, 4, 3, 8, 33};
        int key = 3;

        // call the method
        linear(number, key);
    }
}
