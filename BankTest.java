public class BankTest {
    public static void main(String[] args){
        Bank bank=new Bank();
        bank.openAccount("Maya");
        bank.openAccount("Rohan");
        bank.openAccount("Sita");
        System.out.println("\nAll Accounts");
        bank.listAccounts();
        System.out.println("\nSearching for account 1002:");
        Account found=bank.FindAccount(1002);
        if(found!=null){
            System.out.println("Found:"+found.getAccountNumber());
        }
        else{
            System.out.println("Account not found");
        }

    }
}
