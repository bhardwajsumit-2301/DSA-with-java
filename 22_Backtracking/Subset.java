public class Subset {
    public static void subSet(String str, String ans, int i){
        // base case
        if(i == str.length()){
            if(ans.length() == 0){
                System.out.println("null");
            } else {
                System.out.println(ans);
            }
            return;
        }

        // Yes choice (include character)
        subSet(str, ans + str.charAt(i), i + 1);

        // No choice (exclude character)
        subSet(str, ans, i + 1);
    }

    public static void main(String[] args) {
        String str = "abc";
        subSet(str, "", 0);
    }
}