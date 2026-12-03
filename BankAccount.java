//Question 1(b)
public class BankAccount {
    String accountNumber;
    String ownerName;
    double  balance;

    public BankAccount(String accountNumber, String ownerName, double balance){
        this.accountNumber= accountNumber;
        this.ownerName= ownerName;
        this. balance=balance;
    }
    public void Deposit(double  amount){
        balance += amount;
    }
    public void withdrow(double amount ){
        if(balance >= amount) 
          balance -= amount;
    }
     {
        System.out.println("Insufficient funds");
           }
    public void  printDetalis(){
        System.out.println("Account Number : " + accountNumber);
        System.out.println("Owner Name :" + ownerName);
        System.out.println(" Balance :" + balance);
    }
}

//Question 1(a)
// Difference between Class and Object:
//Class: A class is a blueprint or template used to create objects
//Object: An object is an instance of a class that has its own data and behavior
//Example//
//A BankAccount class is a blueprint. A specific bank account belonging to Layla is an object