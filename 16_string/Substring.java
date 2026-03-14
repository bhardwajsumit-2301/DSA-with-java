public class Substring {
    public static void sub(Integer s, Integer e, String str){
        for(int i=s;i<e;i++ ){
            System.out.print(str.charAt(i));
        }
    }
    public static void main(String[] args) {
        String str = "HelloWorld";

        System.out.print(str.substring(0,5));
        // sub(3,6,str);
    }
}
