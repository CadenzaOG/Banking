package models;

public class OverdraftAccount extends Account {

    private double overdraftLimit;

    public OverdraftAccount(Customer customer,
                            int accountNumber,
                            double initialDeposit,
                            double overdraftLimit
    ) {
        this(customer,accountNumber,initialDeposit);
        setOverdraftLimit(overdraftLimit);
    }

    public OverdraftAccount(Customer customer, int accountNumber, double initialDeposit) {
        super(customer, accountNumber, initialDeposit);
        this.overdraftLimit = 200;
    }

    public OverdraftAccount(Customer customer, int accountNumber) {
        this(customer,accountNumber,0.0);
    }

    public void setOverdraftLimit(double overdraftLimit) {
        this.overdraftLimit = overdraftLimit;
    }

    @Override
    boolean canWithdraw(double amount) {
        return amount <= getBalance() + overdraftLimit;
    }
}
