package org.lessons.java.snack;

public class BankAccount {
    private int numberAccount;
    private double balance;

    public BankAccount(int numberAccount) {
        this.numberAccount = numberAccount;
        this.balance = 0;
    }

    public double getCurrentBalance() {
        return balance;
    }

    public void deposit(double amount) {
        balance = balance + amount;
    }

    public void withdraw(double withdrawAmount) {
        if (withdrawAmount <= balance) {
            balance = balance - withdrawAmount;
        } else {
            System.out.println("Non hai abbastanza soldi");
        }

    }

}
