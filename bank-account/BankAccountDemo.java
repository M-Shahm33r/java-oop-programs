class BankAccount{
    
        private String Account;
        private int Balance;

      BankAccount(String Account,int Balance){
      this.Account= Account;
      this.Balance= Balance;  
    }
    public String getaccount(){
        return Account;
    }
    public int getbalance(){
        return Balance;
    }
    public void setbalance(int Balance ){
        if (Balance>0)
            this.Balance= Balance;
        else
            System.out.println("Invalid Balance");
    }
    public void deposit(int amount){
        if(amount>0)
            Balance+= amount;
    }
    public void withdraw(int amount){
        if (amount>= 0 && amount <= Balance)
            Balance-=amount;
        else
            System.out.println("Invalid Transaction");
    }
}


public class BankAccountDemo{
public static void main (String [] args)  {
    BankAccount acc = new BankAccount("Shahmeer",10000);
    acc.setbalance(10000);
    acc.withdraw(5000);
    System.out.println ( "Final Balance = " + acc.getbalance());
}  
}
