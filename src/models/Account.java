package models;

import java.util.ArrayList;
import java.util.List;

public abstract class Account {

    private List<AccountObserver> accountObservers = new ArrayList<>();

    private final int accountNumber;
    private ArrayList<Transaction> transactions;
    private Customer customer;
    private double balance;
    private double withdrawLimit;

    public Account(Customer customer, int accountNumber) {
        this.transactions = new ArrayList<>();
        this.customer = customer;
        this.balance = 0;
        this.withdrawLimit = 500;
        this.accountNumber = accountNumber;
    }

    public Account(Customer customer, int accountNumber, double initialDeposit) {
        this(customer, accountNumber);
        deposit(initialDeposit);
    }

    abstract boolean canWithdraw(double amount);

    public boolean deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            transactions.add(Transaction.deposit(this, amount));
            notifyObservers();
            return true;
        }
        return false;
    }

    public boolean withdraw(double amount) {
        if (amount <= withdrawLimit && amount > 10 && canWithdraw(amount)) {
            balance -= amount;
            transactions.add(Transaction.withdrawal(this, amount));
            notifyObservers();
            return true;
        }
        return false;
    }

    public boolean purchase(double amount, String purchasedFrom) {
        if (canWithdraw(amount)) {
            balance -= amount;
            transactions.add(Transaction.purchase(this, amount, purchasedFrom));
            return true;
        }
        return false;
    }

   void transfer(Account from, Account to, double amount) {
        if (from.equals(this)) {
            balance -= amount;
            transactions.add(Transaction.transfer(this,amount,this,to));
        } else {
            balance += amount;
            transactions.add(Transaction.transfer(this,amount,from,this));
        }
   }



    public ArrayList<Transaction> getTransactions() {
        return transactions;
    }

    public void setTransactions(ArrayList<Transaction> transactions) {
        this.transactions = transactions;
    }

    public Customer getCustomer() {
        return customer;
    }

    public double getBalance() {
        return balance;
    }

    public Customer getAccountHolder() {
        return customer;
    }

    public double getWithdrawLimit() {
        return withdrawLimit;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public void setAccountHolder(Customer customer) {
        this.customer = customer;
    }


    public void setWithdrawLimit(double withdrawLimit) {
        this.withdrawLimit = withdrawLimit;
    }

    public void registerObserver(AccountObserver observer) {
        accountObservers.add(observer);
    }

    public void removeObserver(AccountObserver observer) {

    }

    public void notifyObservers() {
        for (AccountObserver o: accountObservers) {
            o.update();
        }
    }
}

