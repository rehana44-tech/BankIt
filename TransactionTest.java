public class TransactionTest {
    public static void main(String[] args) {
        Transaction transaction=new Transaction(TransactionType.DEPOSIT,2000);
        System.out.println("Type: "+transaction.getType());
        System.out.println("Amount: "+transaction.getAmount());
        System.out.println("Time: "+transaction.getTimestamp());


    }
}
