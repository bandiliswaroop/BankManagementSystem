package Bank;

public class StudentAccount extends BankAccount {
    private String institutionName;

    public StudentAccount(String name, double balance, String institutionName) {
        super(name, balance);
        this.institutionName = institutionName;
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
        return "Student | " + super.toString() + " | Institute: " + institutionName;
    }
}
