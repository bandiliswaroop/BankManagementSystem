package Bank;

public class CurrentAccount extends BankAccount {
    private String tradeLicense;

    public CurrentAccount(String name, double balance, String tradeLicense) {
        super(name, balance);
        this.tradeLicense = tradeLicense;
    }

    @Override
    public void withdraw(double amt) {
        if (amt > balance) {
            System.out.println("Insufficient balance!");
            return;
        }
        balance -= amt;
    }

    @Override
    public String toString() {
        return "Current | " + super.toString() + " | License: " + tradeLicense;
    }
}
