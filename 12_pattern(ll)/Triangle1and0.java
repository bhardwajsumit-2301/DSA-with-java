public class Triangle1and0 {
        public static void triangle(int n){
        for(int i =1;i<=n;i++){
            for( int j=1;j<=i;j++){
                if((i+j)%2==0)  // here i+j is even
                System.out.print("1");
                else
                System.out.print("0");
            }
            // for(int k=1;k<=n-i;k++){
            //     System.out.print(" ");
            // }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        triangle(5);
    }
}
