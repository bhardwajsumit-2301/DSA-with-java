public class print_largest_string {
    public static void main(String[] args) {
        String fruit[]={"apple","mango","banana"};
        String largest =fruit[0];
        for(int n=0;n<fruit.length;n++){
            if(largest.compareTo(fruit[n])<0){
                largest=fruit[n];
            }
        }
        System.out.println(largest);
    }
}
