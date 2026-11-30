package views.components;

import models.Transaction;
import models.TransactionType;

import javax.swing.table.AbstractTableModel;
import java.text.DecimalFormat;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;
import java.util.ArrayList;
import java.util.Currency;

public class TransactionTableModel extends AbstractTableModel {

    private final ArrayList<Transaction> transactions;

    private final String[] columnNames = new String[] {
            "Date", "Type", "Details", "Amount", "Balance"
    };

    public TransactionTableModel(ArrayList<Transaction> transactions) {
        this.transactions = transactions;
    }

    @Override
    public String getColumnName(int column) {
       return columnNames[column];
    }

    @Override
    public int getRowCount() {
        return transactions.size();
    }

    @Override
    public int getColumnCount() {
        return columnNames.length;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {

        DecimalFormat df = new DecimalFormat("'£'#.##");
        Transaction row = transactions.get((transactions.size() - 1) - rowIndex);
        TransactionType type = row.getTransactionType();
        switch (columnIndex) {
            case 0:
                return row.getDateTime().format(DateTimeFormatter.ofLocalizedDateTime(FormatStyle.SHORT));
            case 1:
                return type.toString();
            case 2:
                return switch (type) {
                    case WITHDRAWAL, DEPOSIT -> "--";
                    case TRANSFER ->
                            row.getTransferredFrom().getAccountNumber() + " --> " + row.getTransferredTo().getAccountNumber();
                    case PURCHASE -> row.getPurchasedFrom();
                };
            case 3:
                return df.format(row.getAmount());
            case 4:
                return df.format(row.getBalance());
            default:
                throw new IndexOutOfBoundsException("");
        }
    }

}
