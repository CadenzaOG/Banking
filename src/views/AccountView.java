package views;

import controllers.AccountController;
import models.Account;
import models.AccountObserver;
import views.components.TransactionPanel;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.text.ParseException;

public class AccountView extends JPanel implements ActionListener, AccountObserver {

    private final AccountController controller;
    private final Account model;
    private final DecimalFormat df = new DecimalFormat("'£'#.##");

    // components
    private JButton depositBtn;
    private JButton withdrawBtn;
    private SpinnerNumberModel depositNumberModel;
    private SpinnerNumberModel withdrawNumberModel;
    private JSpinner depositField;
    private JSpinner withdrawField;
    private JLabel balanceLabel;
    TransactionPanel transactionPanel;

    public AccountView(AccountController controller, Account model) {
        this.controller = controller;
        this.model = model;
        model.registerObserver(this);
    }

    public void createView() {

        // Temporary view layout -- to be composed of smaller Panels.

        setBorder(new EmptyBorder(0,0,0,0));
        setLayout(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();

        c.weightx = 1.0;
        c.weighty = 0.0;
        c.fill = GridBagConstraints.BOTH;

        JLabel numberLabel = new JLabel("Account # " + model.getAccountNumber());
        numberLabel.setFont(new Font("Arial", Font.BOLD, 14));
        JLabel nameLabel = new JLabel("Name: " + model.getCustomer().getName());
        nameLabel.setFont(new Font("Arial", Font.BOLD, 14));

        c.insets = new Insets(10,10,0,10);
        c.fill = GridBagConstraints.HORIZONTAL;
        c.gridx = 0;
        c.gridy = 0;

        add(numberLabel,c);

        c.gridx = 0;
        c.gridy = 1;

        add(nameLabel,c);

        balanceLabel = new JLabel("Balance: " + df.format(model.getBalance()));
        balanceLabel.setFont(new Font("Arial", Font.BOLD, 14));

        c.gridx = 0;
        c.gridy = 2;

        add(balanceLabel,c);

        JLabel withdrawLabel = new JLabel("Withdraw");
        withdrawNumberModel = new SpinnerNumberModel(10, 10.0, 1000.0, 0.01);
        withdrawField = new JSpinner(withdrawNumberModel);
        withdrawBtn = new JButton("Withdraw");
        withdrawBtn.addActionListener(this);

        c.gridx = 1;
        c.gridy = 0;

        add(withdrawLabel,c);

        c.gridx = 2;
        c.gridy = 0;

        add(withdrawField,c);

        c.gridx = 3;
        c.gridy = 0;

        add(withdrawBtn,c);

        depositNumberModel = new SpinnerNumberModel(1 , 1, 1000.0, 0.01);
        JLabel depositLabel = new JLabel("Deposit");
        depositField = new JSpinner(depositNumberModel);
        depositBtn = new JButton("Deposit");
        depositBtn.addActionListener(this);

        c.gridx = 1;
        c.gridy = 1;

        add(depositLabel,c);

        c.gridx = 2;
        c.gridy = 1;

        add(depositField,c);

        c.gridx = 3;
        c.gridy = 1;

        add(depositBtn, c);

        c.gridx = 0;
        c.gridy = 3;
        c.gridwidth = 4;

        transactionPanel = new TransactionPanel();
        transactionPanel.setTransactions(model.getTransactions());

        add(transactionPanel,c);
        setPreferredSize(new Dimension(700,600));
        // Add components
    }


    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == withdrawBtn) {
            try {
                withdrawField.commitEdit();
            } catch (ParseException ex) {
                throw new RuntimeException(ex);
            }
            double amount = withdrawNumberModel.getNumber().doubleValue();
            controller.withdraw(amount);
        }

        if (e.getSource() == depositBtn) {
            try {
                depositField.commitEdit();
            } catch (ParseException ex) {
                throw new RuntimeException(ex);
            }
            double amount = depositNumberModel.getNumber().doubleValue();
            controller.deposit(amount);
        }
    }

    @Override
    public void update() {
        balanceLabel.setText("Balance: " + df.format(model.getBalance()));
        transactionPanel.setTransactions(model.getTransactions());
    }
}
