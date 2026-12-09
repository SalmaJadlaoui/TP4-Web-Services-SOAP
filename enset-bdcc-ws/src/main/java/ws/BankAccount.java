package ws;

import java.util.Date;

public class BankAccount {

    private int accountId;
    private double balance;
    private Date createdAt;

    public BankAccount(int accountId, double balance, Date createdAt) {
        this.accountId = accountId;
        this.balance = balance;
        this.createdAt = createdAt;
    }

    public int getAccountId() {
        return accountId;
    }

    public void setAccountId(int accountId) {
        this.accountId = accountId;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public Date getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }
}
