
public class string {

    public static void letter(String str){
        for(int i=0; i<str.length(); i++){
            System.out.print(str.charAt(i) + " ");
        }
    }
    public static void main(String[] args) {
        // declare string
        // char arr[] = {'A','C','U' };
        // String str1 = "Sumit Bhardwaj";
        // String str2 = new String("Sumit");  // object

        // String Full_Name = "Sumit Bhardwaj";
        // System.out.println(Full_Name.length());

        //concatenation
        String firstName = "Sumit";
        String lastName = "Bhardwaj";
        String fullName = firstName + " " + lastName;

        letter(fullName);
    }

}
