import java.util.ArrayList;
import java.util.List;

public class Bank {
    private List<Account> accounts;
    public Bank(){
        accounts=new ArrayList<>();
    }
    public void openAccount(String name){
        int accountNumber=1001+accounts.size();
        Account account=new Account(accountNumber,name);
        accounts.add(account);
        System.out.println("Account successfully created");
        System.out.println("Account Number: "+accountNumber);
    }
    public Account FindAccount(int accountNumber){
        for(Account account:accounts){
            if(account.getAccountNumber()==accountNumber){
                return account;
            }
        }
        return null;
    }
    public void listAccounts(){
        for(Account account:accounts){
            System.out.println("Account Number:"+account.getAccountNumber());
        }
    }
}
