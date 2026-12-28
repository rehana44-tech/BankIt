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
}
