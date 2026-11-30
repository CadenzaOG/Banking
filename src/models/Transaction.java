package models;

import java.time.LocalDateTime;

public class Transaction {

    private LocalDateTime dateTime;
    private TransactionType transactionType;
    private Account account;
    private Account transferredFrom;
    private Account transferredTo;
    private String purchasedFrom;
    private double balance;
    private double amount;

    private Transaction(
            TransactionType transactionType,
            Account account,
            Account transferredFrom,
            Account transferredTo,
            double balance,
            double amount,
            String purchasedFrom)
    {
        this.transactionType = transactionType;
        this.account = account;
        this.transferredFrom = transferredFrom;
        this.transferredTo = transferredTo;
        this.balance = balance;
        this.amount = amount;
        this.purchasedFrom = purchasedFrom;
        this.dateTime = LocalDateTime.now();
    }

    public static Transaction withdrawal(Account account, double amount) {

        System.out.println("Amount withdrawn: " + amount);
        return new Transaction(
                TransactionType.WITHDRAWAL,
                account,
                null,
                null,
                account.getBalance(),
                amount,
                null
        );
    }

    public static Transaction deposit(Account account, double amount) {
        return new Transaction(
                TransactionType.DEPOSIT,
                account,
                null,
                null,
                account.getBalance(),
                amount,
                null
        );
    }

    public static Transaction purchase(Account account, double amount, String purchasedFrom) {
        return new Transaction(
                TransactionType.PURCHASE,
                account,
                null,
                null,
                account.getBalance(),
                amount,
                purchasedFrom
        );
    }

    public static Transaction transfer(Account account, double amount, Account transferredFrom, Account transferredTo) {
        return new Transaction(
                TransactionType.TRANSFER,
                account,
                transferredFrom,
                transferredTo,
                account.getBalance(),
                amount,
                null
        );
    }

    public LocalDateTime getDateTime() {
        return dateTime;
    }

    public void setDateTime(LocalDateTime dateTime) {
        this.dateTime = dateTime;
    }

    public TransactionType getTransactionType() {
        return transactionType;
    }

    public void setTransactionType(TransactionType transactionType) {
        this.transactionType = transactionType;
    }

    public Account getAccount() {
        return account;
    }

    public void setAccount(Account account) {
        this.account = account;
    }

    public Account getTransferredFrom() {
        return transferredFrom;
    }

    public void setTransferredFrom(Account transferredFrom) {
        this.transferredFrom = transferredFrom;
    }

    public Account getTransferredTo() {
        return transferredTo;
    }

    public void setTransferredTo(Account transferredTo) {
        this.transferredTo = transferredTo;
    }

    public String getPurchasedFrom() {
        return purchasedFrom;
    }

    public void setPurchasedFrom(String purchasedFrom) {
        this.purchasedFrom = purchasedFrom;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }
}
