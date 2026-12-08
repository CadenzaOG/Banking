package models;

import java.util.ArrayList;

public class Customer {

    private ArrayList<Account> accounts;
    private String name;
    private int customerNumber;

    public Customer(String name, int customerNumber) {
        this.name = name;
        this.customerNumber = customerNumber;
        this.accounts = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void addAccount(Account account) {
        accounts.add(account
        );
    }

    public void setName(String name) {
        this.name = name;
    }

}
