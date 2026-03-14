public class Character_pattern {
    public static void main(String[] args) {
        int n = 4;
        char ch = 'A';

        for(int l =1; l<=n;l++){
            for(int chars =1;chars<=l;chars++){
                System.out.print(ch);
                ch++;
            }
            System.out.println();
        }
    }
}
