package Bank;

import java.io.Serializable;

public abstract class BankAccount implements Serializable {
    private static final long serialVersionUID = 1L;
    public String acc_num;
    public String name;
    protected double balance;

    public BankAccount(String name, double balance) {
        this.name = name;
        this.balance = balance;
        this.acc_num = "ACC" + (int)(Math.random() * 10000);
    }

    public double getbalance() {
        return balance;
    }

    public void deposit(double amt) {
        balance += amt;
    }

    public abstract void withdraw(double amt);

    @Override
    public String toString() {
        return acc_num + " | " + name + " | Balance: " + balance;
    }
}
