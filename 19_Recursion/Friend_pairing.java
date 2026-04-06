public class Friend_pairing {
    public static int friend(int n){
        if(n==1 || n==2)
            return n;
        int fnm1 =friend(n-1);

        int fnm2 = (n-1) * friend(n-2);

        int totalway = fnm1 + fnm2;

        return totalway;
    }
    public static void main(String[] args) {
        System.out.println(friend(5));
    }
}
