package models;

public class CurrentAccount extends Account {


    public CurrentAccount(Customer customer, int accountNumber) {
        super(customer, accountNumber);
    }

    public CurrentAccount(Customer customer, int accountNumber, double initialDeposit) {
        super(customer, accountNumber, initialDeposit);
    }

    @Override
    boolean canWithdraw(double amount) {
        return amount <= this.getBalance();
    }
}
