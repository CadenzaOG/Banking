package controllers;

import models.Account;
import views.AccountView;

public class AccountController {

    private Account model;
    private AccountView view;

    public AccountController(Account model) {
        this.model = model;
        view = new AccountView(this, model);
        view.createView();
    }

    public AccountView getView() {
        return view;
    }

    public void withdraw(double amount) {
        model.withdraw(amount);
    }

    public void deposit(double amount) {
        model.deposit(amount);
    }

    public void transfer(int to, int from, double amount) {}

    // so on...

}
