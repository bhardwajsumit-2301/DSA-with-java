public class StringCompression{
    public static String compression(String str){
        String newstr ="";
        for(int i =0; i< str.length();i++){
            Integer count =1;   // used to count the letter
            while(i<str.length()-1 && str.charAt(i) == str.charAt(i+1)){
                count++;
                i++;
            }
            newstr += str.charAt(i);   // it used to print string -> abc
            if(count>1){
                newstr += count.toString();  // it used to add number -> a3
            }

        }
        return newstr;
    }
    public static void main(String[] args) {
        String str = "aaabbcccdd";
        System.out.println(compression(str));
    }
}