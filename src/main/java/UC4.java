class BankAccount {
    private String name;
    private int accNo;
    private double balance;
    BankAccount(String name, int accNo, double balance) {
        this.name = name;
        this.accNo = accNo;
        this.balance = balance;
    }

    void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited: " + amount);
    }

    void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn: " + amount);
        } else {
            System.out.println("Insufficient Balance");
        }
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Account No: " + accNo);
        System.out.println("Balance: " + balance);
    }
}

public class UC4{
    public static void main(String[] args) {
        BankAccount obj = new BankAccount("Ananth", 12345, 5000);

        obj.deposit(1000);
        obj.withdraw(2000);
        obj.display();
    }
}