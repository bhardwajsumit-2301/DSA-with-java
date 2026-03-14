public class Inverted_halfno_pyramid {
    public static void number_pyramid(int n){
        for(int i=0;i<=n;i++){
            for(int j=1;j<=n-i;j++){
                System.out.print(j);
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        number_pyramid(5);
    }
}
