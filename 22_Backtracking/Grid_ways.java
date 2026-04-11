public class Grid_ways {
    public static int Gridways(int i, int j, int n , int m){
        //base case
        if(i == n-1 && j == m-1){
            return 1;
        }
        else if(i == n || j == m){
            return 0;
        }

        //kaam
        int w1 = Gridways(i+1, j, n, m);// down
        int w2 = Gridways(i, j +1, n, m); // right
        int total_ways = w1 + w2;
        return total_ways;
    }
    public static void main(String[] args) {
        int n = 3 , m = 3;
        System.out.println(Gridways(0, 0, n , m));
    }
    
}
