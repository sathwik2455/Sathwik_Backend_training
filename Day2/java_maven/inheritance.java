class Banks {
    private String accountHolder;
    private long accountNumber;
    private double balance;

    public Banks() {
    }

    public Banks(String name, long number, double balance) {
        this.accountHolder = name;
        this.accountNumber = number;
        this.balance = balance;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public long getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public void setAccountHolder(String name) {
        if (name != null && !name.isBlank()) {
            this.accountHolder = name;
        }
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("amount deposited");
        } else {
            System.out.println("invalid amount");
        }
    }
}

class SavingsAccount extends Banks {
    private double interestRate;

    public SavingsAccount() {
        super();
    }

    public SavingsAccount(String name, long number, double balance, double interestRate) {
        super(name, number, balance);
        this.interestRate = interestRate;
    }

    public SavingsAccount(String name, long number, double balance) {
        super(name, number, balance);
    }

    public void addInterest() {
        double interest = getBalance() * (interestRate / 100.0);
        deposit(interest);
    }
}

public class inheritance {
    public static void main(String[] args) {
        Banks b = new Banks("sathwik", 123456, 50000);
        SavingsAccount s = new SavingsAccount("Sathwik", 101, 50000, 4.0);

        s.deposit(5000);
        s.addInterest();
        System.out.println("Final Balance: " + s.getBalance());
    }
}