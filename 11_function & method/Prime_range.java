public class Prime_range {
    public static boolean  isPrime(int n){    // here return type in bollean
        for(int i = 2; i<=Math.sqrt(n);i++){
            if(n%i==0){
                return false;
            }
        }
        return true;
    }
    public static void PrimeInRange(int n) {
        for(int i =2;i<=n;i++){
            if(isPrime(i) ) { // True
                System.out.print(i+" ");
            }
        }
        System.out.println();
    }
    public static void main(String[] args) {
        PrimeInRange(20);
    }
}
