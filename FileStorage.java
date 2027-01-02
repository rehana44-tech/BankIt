import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.ArrayList;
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
     public List<Account> loadAccounts(String path){
           List<Account> accounts=new ArrayList<>();
           try(BufferedReader reader=new BufferedReader(new FileReader(path))){
             String line;
             while((line=reader.readLine())!=null){
                String[] parts=line.split(",");
                if(parts[0].equals("ACCOUNT")){
                  int accountNumber = Integer.parseInt(parts[1]);
                  String holderName = parts[2];
                  double balance = Double.parseDouble(parts[3]);
                  Account account = new Account(accountNumber, holderName, balance);
                 accounts.add(account);
                }else if(parts[0].equals("TRANSACTION")){
                  int accountNumber=Integer.parseInt(parts[1]);
                  TransactionType type = TransactionType.valueOf(parts[2]);
                  double amount = Double.parseDouble(parts[3]);
                  LocalDateTime timestamp = LocalDateTime.parse(parts[4]);
                  Account foundAccount=null;
                  for(Account account: accounts){
                    if(account.getAccountNumber()==accountNumber){
                        foundAccount=account;
                        break;
                    }
                  }
                }
             }
           }catch(IOException e){
            System.out.println("Error loading accounts: "+e.getMessage());
           }
           return accounts;
        }
}
