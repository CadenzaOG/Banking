import models.*;
import views.components.TransactionPanel;

import javax.swing.*;
import java.awt.*;

public class Main {

    private static void createUI() {

        Customer customer1 = new Customer("John Smith", 1);
        Customer customer2 = new Customer("David Wilson", 2);

        Account account1 = new CurrentAccount(customer1, 10001, 1500);
        Account account2 = new OverdraftAccount(customer2, 10002, 500, 200);


        account1.deposit(250);
        account1.purchase(24.99, "Amazon");
        account1.withdraw(100);
        account1.purchase(45.50, "Tesco");
        account1.deposit(1200);
        account1.purchase(12.99, "Steam");
        account1.withdraw(50);

        account1.getTransactions().add(
                Transaction.transfer(account1, 150, account1, account2)
        );

        TransactionPanel transactionPanel = new TransactionPanel();
        transactionPanel.setTransactions(account1.getTransactions());


        JFrame window = new JFrame("Banking app");

        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//        window.setPreferredSize(new Dimension(800, 600));
        window.add(transactionPanel);
        window.pack();
        window.setLocationRelativeTo(null);
//        window.setUndecorated(true);
//        window.getRootPane().setWindowDecorationStyle(JRootPane.COLOR_CHOOSER_DIALOG);
        window.setResizable(true);
        window.setVisible(true);

    }

    public static void main(String[] args) {

        // https://docs.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html#available
        try {
            UIManager.setLookAndFeel(
                    "javax.swing.plaf.nimbus.NimbusLookAndFeel"
            );

        } catch (UnsupportedLookAndFeelException e) {
            e.printStackTrace();
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        } catch (InstantiationException e) {
            e.printStackTrace();
        } catch (IllegalAccessException e) {
            e.printStackTrace();
        }
        SwingUtilities.invokeLater(Main::createUI);
    }
}