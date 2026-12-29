import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        Bank bank=new Bank();
        int choice;
       
        do{
            System.out.println("--Bank Menu--");
            System.out.println("1. Open Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. List Accounts");
            System.out.println("5. Exit");

            System.out.println("Enter your choice: ");
            choice=sc.nextInt();
            switch(choice){
                case 1:
                    System.out.println("Enter account holder name: ");
                    sc.nextLine();
                    String name=sc.nextLine();
                    bank.openAccount(name);
                    break;
                case 2:
                   System.out.print("Enter account number: ");
                   int depositAccountNumber = sc.nextInt();
                   Account depositAccount = bank.FindAccount(depositAccountNumber);

                   if (depositAccount != null) {
                   System.out.print("Enter deposit amount: ");
                   double amount = sc.nextDouble();

                   if (depositAccount.deposit(amount)) {
                   System.out.println("Deposit successful!");
                   } else {
                    System.out.println("Invalid deposit amount.");
                   }

                } else {
                   System.out.println("Account not found.");
                } 
                    break; 
                case 3:
                    System.out.println("Enter account number: ");
                    int withdrawAccountNumber=sc.nextInt();
                    Account withdrawAccount=bank.FindAccount(withdrawAccountNumber);
                    if(withdrawAccount!=null){
                        System.out.println("Enter withdrawal amount: ");
                        double amount=sc.nextDouble();
                        if(withdrawAccount.withdraw(amount)){
                            System.out.println("Withdrawal successful!");
                        }
                        else{
                            System.out.println("Invalid withdrawal amount or insufficient balance.");
                        }
                    }
                    else{
                        System.out.println("Account not found.");
                    }
                    break;    
                case 4:
                    bank.listAccounts();
                    break;    
                case 5:
                    System.out.println("Thank you for using the bank.");
                    break;    
                default:
                    System.out.println("Invalid choice.Try again.");
            }                   
            }while(choice!=5);
            sc.close();

        }
}


