package views.components;

import models.Transaction;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class TransactionPanel extends JPanel {

    private TransactionTableModel model;
    private final JTable table;

    public TransactionPanel() {
        setLayout(new BorderLayout());

        model = new TransactionTableModel(new ArrayList<>());
        table = new JTable(model);

        add(new JScrollPane(table),BorderLayout.CENTER);
    }

    public void setTransactions(ArrayList<Transaction> transactions) {
        TransactionTableModel model = new TransactionTableModel(transactions);
        this.table.setModel(model);
    }
}
