public class Account{
    private int accountNumber;
    private String holderName;
    private double balance;
    public Account (int accountNumber,String holderName){
        this.accountNumber=accountNumber;
        this.holderName=holderName;
        this.balance=0.0;
        }
        public int getAccountNumber(){
            return accountNumber;
        }
        public boolean deposit(double amount){
            if(amount<=0){
                return false;
            }
            balance+=amount;
            return true;
        }
        public boolean withdraw(double amount){
            if(amount<=0||amount>balance){
                return false;
            }
            balance-=amount;
            return true;
        }
    }

