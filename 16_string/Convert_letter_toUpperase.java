public class Convert_letter_toUpperase {
    public static String uppercase(String str){
        StringBuilder sb = new StringBuilder("");

        char ch = Character.toUpperCase(str.charAt(0)); // it is used for first word
        sb.append(ch);

        for(int i=1;i<str.length();i++){
            if(str.charAt(i)==' ' && i<str.length()-1){   // here i<str.length()-1 is used to ignor last space in the statement
                sb.append(str.charAt(i));
                i++;
                sb.append(Character.toUpperCase(str.charAt(i)));

            }
            else{
                sb.append(str.charAt(i));
        }
        
    }
        return sb.toString();

    }
    public static void main(String[] args) {
        String str = "hi, i am sumit bhardwaj";
        System.out.println(uppercase(str));
    }
}
