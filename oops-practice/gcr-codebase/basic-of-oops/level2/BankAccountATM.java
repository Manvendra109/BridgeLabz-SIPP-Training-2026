public class BankAccountATM {
    String accountHolder;
    String accountNumber;
    double balance;

    public BankAccountATM(String accountHolder, String accountNumber, double balance) {
        this.accountHolder = accountHolder;
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
        } else {
            System.out.println("Insufficient balance");
        }
    }

    public void displayBalance() {
        System.out.println("Current Balance: " + balance);
    }

    public static void main(String[] args) {
        BankAccountATM account = new BankAccountATM("Karan", "AC12345", 10000);
        account.deposit(2500);
        account.withdraw(3000);
        account.displayBalance();
    }
}