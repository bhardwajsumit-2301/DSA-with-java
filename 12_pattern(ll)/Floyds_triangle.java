public class Floyds_triangle {
        public static void triangle(int n){
        int counter =1;
        for(int i =1;i<=n;i++){
            for( int j=1;j<=i;j++){
                System.out.print(counter);
                counter++;
            }
            for(int k=1;k<=n-i;k++){
                System.out.print(" ");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        triangle(4);
    }
}
