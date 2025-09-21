package Task5;

public class BankAccount {
    String ownerName;
    double balance;


    public BankAccount(String ownerName, double balance) {
        this.ownerName = ownerName;
        this.balance = balance;
    }

public double deposit(double amount) {
    balance+=amount;
    System.out.println( amount +" mebleg elave edildi balans:  " + balance);
        return balance ;
}
public double withdraw(double amount) {
    if (balance >= amount) {
        balance -= amount;
        System.out.println(" Withdraw Success " + balance);
    } else {
        System.out.println("Not enough balance");
    }


    return balance;
}

    @Override
    public String toString() {
        return "BankAccount{" +
                "ownerName='" + ownerName + '\'' +
                ", balance=" + balance +
                '}';
    }
}
