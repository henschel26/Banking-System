public class BankApp{
    public static void main(String args[]){
        BankDemo account= new BankDemo("john",10000,1234);

      System.out.println(account.getBalance(1234));
      // deposit
      System.out.println(account.deposit(500));
      //withdraw
      System.out.println(account.withdraw(1234,1000));
    }
}