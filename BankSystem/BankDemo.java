    public class BankDemo{
    private String AccountName;
    private double balance;
    private int pin;
// constractor

    public BankDemo(String AccountName,double balance, int pin){
        this.AccountName = AccountName;
        this.balance = balance;
        this.pin= pin;
    }

    public String getAccountName(){
        return AccountName;
    }

    public double getBalance(int Enteredpin){
        
        if(Enteredpin == pin ){
        return balance;
        }
        else{ 
        throw new SecurityException("Incorrect pin: Accese denied");
        } 
    }

    public double deposit(double amount){
        balance+=amount;
        return balance;

    }
    public double withdraw(int Enterpin, double withdrawamount){

        if(Enterpin==pin && balance>withdrawamount )
        {
            balance=balance - withdrawamount;
            return balance;

        }
        else if( Enterpin != pin) {
            throw new  SecurityException("Incorrect pin: Accese denied");
            
        }

            else if(balance <= withdrawamount){
                System.out.println("Insufficient Fund ") ;
            }

            return balance;
    }
        
    }



