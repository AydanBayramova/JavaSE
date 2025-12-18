package consoleBankProject;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Scanner;

public class Account {

    private String accountNumber;

    private String ownerName;

    private double balance;


    public void setAccountNumber(String accountNumber) {

        if (accountNumber == null || accountNumber.length()<4) {
            System.out.println("ERROR DURING SET ACCOUNT NUMBER");
            return;
        }
        this.accountNumber = accountNumber;
    }

    public void setOwnerName(String ownerName) {

        if (ownerName == null || ownerName.length() < 3) {
            System.out.println("Invalid owner name");
            return;
        }
        this.ownerName = ownerName;
    }

    public void setBalance(double balance) {
        if (balance < 0) {
            System.out.println("Balance cannot negative");
            return;
        }
        this.balance = balance;
    }

    public Account(String accountNumber, String ownerName, double balance) {
        setAccountNumber(accountNumber);
        setOwnerName(ownerName);
        setBalance(balance);
    }



    public void deposit(double amount) {
        if (amount < 0) {
            System.out.println("Amount can't be negative");
            return;
        }
        this.balance += amount;
    }

    public void withdraw(double amount) {
        if (balance < amount) {
            System.out.println("Not enough money to withdraw");
            return;
        }
        this.balance -= amount;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public double getBalance() {
        return balance;
    }

    @Override
    public String toString() {
        return "Account{" +
                "accountNumber='" + accountNumber + '\'' +
                ", ownerName='" + ownerName + '\'' +
                ", balance=" + balance +
                '}';
    }
}
