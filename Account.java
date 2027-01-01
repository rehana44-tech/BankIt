import java.util.ArrayList;
import java.util.List;
public class Account{
    private int accountNumber;
    private String holderName;
    private double balance;
    private List<Transaction> transactions;
    public Account (int accountNumber,String holderName){
        this.accountNumber=accountNumber;
        this.holderName=holderName;
        this.balance=0.0;
        this.transactions=new ArrayList<>();
        }
        public Account (int accountNumber,String holderName,double balance){
        this.accountNumber=accountNumber;
        this.holderName=holderName;
        this.balance=balance;
        this.transactions=new ArrayList<>();
        }
        public void addTransaction(Transaction transaction){
            transactions.add(transaction);
        }
        public int getAccountNumber(){
            return accountNumber;
        }
        public String getHolderName(){
            return holderName;
        }
        public double getBalance(){
            return balance;
        }
        public List<Transaction> getTransactions(){
            return transactions;
        }
        public boolean deposit(double amount){
            if(amount<=0){
                return false;
            }
            balance+=amount;
            transactions.add(new Transaction(TransactionType.DEPOSIT, amount));  

            return true;
        }
        public boolean withdraw(double amount){
            if(amount<=0||amount>balance){
                return false;
            }
            balance-=amount;
            transactions.add(new Transaction(TransactionType.WITHDRAWAL, amount));
            return true;
        }
        public void printStatement(){
            if(transactions.isEmpty()){
                System.out.println("No transactions yet");
                return;
            }
            for(Transaction transaction:transactions){
                System.out.println(transaction.getTimestamp()+" | "+transaction.getType()+" | "+transaction.getAmount());
            }
        }
    }

