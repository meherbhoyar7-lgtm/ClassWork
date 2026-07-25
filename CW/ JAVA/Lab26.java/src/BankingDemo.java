class Account {
    protected double balance;

    public Account(double balance) { this.balance = balance; }

    public void deposit(double amt) { balance += amt; }
    public boolean withdraw(double amt) {
        if (amt <= balance) { balance -= amt; return true; }
        return false;
    }
    public double getBalance() { return balance; }
}

class SavingsAccount extends Account {
    private double limit;

    public SavingsAccount(double balance, double limit) {
        super(balance);
        this.limit = limit;
    }

    @Override
    public boolean withdraw(double amt) {
        return amt <= limit && super.withdraw(amt);
    }
}

class InterestAccount extends Account {
    private double rate;

    public InterestAccount(double balance, double rate) {
        super(balance);
        this.rate = rate;
    }

    public void addInterest() {
        balance += balance * rate;
    }
}

// Usage example
public class BankingDemo {
    public static void main(String[] args) {
        SavingsAccount sav = new SavingsAccount(1000, 500);
        sav.withdraw(400);
        System.out.println("Savings: " + sav.getBalance());

        InterestAccount intAcc = new InterestAccount(1000, 0.05);
        intAcc.addInterest();
        System.out.println("Interest: " + intAcc.getBalance());
    }
}
