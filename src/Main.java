import com.formdev.flatlaf.intellijthemes.FlatDarkFlatIJTheme;
import controllers.AccountController;
import models.*;
import views.AccountView;
import views.components.TransactionPanel;

import javax.swing.*;
import java.awt.*;

public class Main {

    private static void createUI() {
        Bank bank = new Bank();
//        Customer customer1 = new Customer("John Smith", 1);
        int customerNumber = bank.createCustomer("Bob");
        int customerNumber2 = bank.createCustomer("Alice");
        Customer customer1 = bank.getCustomer(customerNumber);
        Customer customer2 = bank.getCustomer(customerNumber2);
//        Customer customer2 = new Customer("Bob",2);
//        Account account1 = new CurrentAccount(customer1, 10001, 1500);
//        Account account2 = new OverdraftAccount(customer2,10002, 0);

        Account account1 = bank.getAccount(
                bank.createCurrentAccount(customer1, 0)
        );

        Account account2 = bank.getAccount(
                bank.createOverdraftAccount(customer2, 1500.0, 400.0)
        );

        bank.transfer(customerNumber2, customerNumber, 300);

        account1.deposit(250);
        account1.purchase(24.99, "Amazon");
        account1.withdraw(100);
        account1.purchase(45.50, "Tesco");
        account1.deposit(1200);
        account1.purchase(12.99, "Steam");
        account1.withdraw(50);


        AccountController ac = new AccountController(account2);
        AccountView accountView = ac.getView();

        JFrame window = new JFrame("Banking app");

        JPanel pane = new JPanel(new BorderLayout());
        pane.add(accountView);

        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.add(pane);
        window.pack();
        window.setLocationRelativeTo(null);
//        window.setUndecorated(true);
//        window.getRootPane().setWindowDecorationStyle(JRootPane.COLOR_CHOOSER_DIALOG);
        window.setResizable(false);
        window.setVisible(true);

    }



    public static void main(String[] args) {

        // https://docs.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html#available
//        try {
//            UIManager.setLookAndFeel(
//                    "javax.swing.plaf.nimbus.NimbusLookAndFeel"
//            );
//
//        } catch (UnsupportedLookAndFeelException e) {
//            e.printStackTrace();
//        } catch (ClassNotFoundException e) {
//            e.printStackTrace();
//        } catch (InstantiationException e) {
//            e.printStackTrace();
//        } catch (IllegalAccessException e) {
//            e.printStackTrace();
//        }

        FlatDarkFlatIJTheme.setup();
        UIManager.put( "Component.focusWidth", 0 );
        UIManager.put( "Component.innerFocusWidth", 0 );
        SwingUtilities.invokeLater(Main::createUI);
    }
}