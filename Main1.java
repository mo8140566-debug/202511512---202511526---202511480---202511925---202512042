//Question 1
public class Main1 {
    public static void main(String[] args) {
        BankAccount account= new BankAccount("123890","Layla",1000);
        account.Deposit(10000);
        account.withdrow(2000);
        account.printDetalis();
    }
}