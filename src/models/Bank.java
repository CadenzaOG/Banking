package models;

import java.util.HashMap;

public class Bank {

    private static int nextAccountNumber;
    private static int nextCustomerNumber;

    private HashMap<Integer,Customer> customers;
    private HashMap<Integer,Account> accounts;

    public Bank() {
        this.customers = new HashMap<>();
        this.accounts = new HashMap<>();
    }

    public int createCurrentAccount(Customer customer,double initialDeposit) {
        int accountNumber = nextAccountNumber++;
        Account account = new CurrentAccount(customer,accountNumber,initialDeposit);
        customer.addAccount(account);
        accounts.putIfAbsent(accountNumber,account);
        return accountNumber;
    }

    public int createOverdraftAccount(Customer customer,double initialDeposit, double overdraftLimit) {
        int accountNumber = nextAccountNumber++;
        Account account = new OverdraftAccount(customer,accountNumber,initialDeposit,overdraftLimit);
        customer.addAccount(account);
        accounts.putIfAbsent(accountNumber,account);
        return accountNumber;
    }

    public int createCustomer(String name) {
        int customerNumber = nextCustomerNumber++;
        customers.putIfAbsent(customerNumber,new Customer(name,customerNumber));
        return customerNumber;
    }

    public TransferResponse transfer(int from, int to, double amount) {
        Account sender = getAccount(from);
        Account recipient = getAccount(to);
        boolean fundsAvailable = sender.canWithdraw(amount);

        if (recipient == null) {
            return TransferResponse.RECIPIENT_NOT_FOUND;
        }

        if (!fundsAvailable) {
            return TransferResponse.INSUFFICIENT_FUNDS;
        }

        if (amount <= 0) {
            return TransferResponse.INVALID_AMOUNT;
        }

        sender.transfer(sender,recipient,amount);
        recipient.transfer(sender,recipient,amount);
        return TransferResponse.SUCCESS;
    }

    public Customer getCustomer(int customerNumber) {
        return customers.get(customerNumber
        );
    }

    public Account getAccount(int accountNumber) {
        if (accounts.containsKey(accountNumber)) {
            return accounts.get(accountNumber);
        }
        return null;
    }



}
