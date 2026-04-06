public class Access_modifier {
    
    public static void main(String args[]) {
        
        BankAccount myAcc = new BankAccount();
        myAcc.username="Sumit";
        // myAcc.password="jdjsdfjf";  //not access
        myAcc.setPassword("hdkjhsfdj");


    }
}
class BankAccount {
        public String username;
        private String password;
        public void setPassword(String pwd){
            password =pwd;
        }
    }
