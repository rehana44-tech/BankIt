import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;
public class FileStorage {
    public void saveAccounts(List<Account> accounts,String path){
        try(BufferedWriter writer=new BufferedWriter(new FileWriter(path))){
           for(Account account:accounts){
            writer.write("ACCOUNT," + account.getAccountNumber() + "," 
             + account.getHolderName() + "," 
             + account.getBalance());

            writer.newLine();
            for(Transaction transaction:account.getTransactions()){
               writer.write("TRANSACTION,"
        + account.getAccountNumber() + ","
        + transaction.getType() + ","
        + transaction.getAmount() + ","
        + transaction.getTimestamp());

writer.newLine(); 
            }
           }
        }catch(IOException e){
            System.out.println("Error saving accounts: "+e.getMessage());
        }
    }
}
