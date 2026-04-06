public class X_toPower_n_optimize {  //O(logn)
    public static int power(int x, int n){
        if(n ==0)
            return 1;
        
        int halfpower = power(x, n/2);
        int halfpowerSq = halfpower * halfpower;

        if(n % 2 != 0){   // For odd power 
            halfpowerSq = x * halfpowerSq;
        }
        
        return halfpowerSq;
    }
    public static void main(String[] args) {
        int x =2;
        int n = 5;
        System.out.println(power(x, n));
    }
}
