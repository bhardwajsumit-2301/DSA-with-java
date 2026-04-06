public class Tiling_problem {
    public static int tiling(int n){
        // base
        if(n==0 || n==1){
            return 1;
        }

        //Kaam
        //vertical choice
        int fnm1 = tiling(n-1);

        //horizontal choice
        int fnm2 = tiling(n-2);

        int totalway = fnm1 + fnm2;
        return totalway;
    }
    public static void main(String[] args) {
        System.out.println(4);
    }
}
