public class Reverse_ofa_number {
    public static void main(String args[]){
        int num =2301;
        while(num >0){
            int lastdigit = num % 10;
            System.out.print(lastdigit);
            num = num / 10;
        }
        //System.out.println();
    }
}
