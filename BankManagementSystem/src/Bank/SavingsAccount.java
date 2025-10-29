package Bank;

public class SavingsAccount extends BankAccount {
    private double maxWithdrawLimit;

    public SavingsAccount(String name, double balance, double maxWithdrawLimit) {
        super(name, balance);
        this.maxWithdrawLimit = maxWithdrawLimit;
    }

    @Override
    public void withdraw(double amt) {
        if (amt > maxWithdrawLimit) {
            System.out.println("Withdrawal exceeds limit!");
            return;
        }
        if (amt > balance) {
            System.out.println("Insufficient balance!");
            return;
        }
        balance -= amt;
    }

    @Override
    public String toString() {
        return "Savings | " + super.toString();
    }
}
