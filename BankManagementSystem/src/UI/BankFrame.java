package UI;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import Bank.*;
import Exceptions.*;

public class BankFrame extends JFrame {
    private static final long serialVersionUID = 1L;
    private Bank bank;
    private JTextField nameField, balanceField, limitField, tradeField;
    private DefaultListModel<String> accountListModel;
    private JList<String> accountList;

    public BankFrame() {
        bank = new Bank();
        setTitle("🏦 Bank Management System");
        setSize(600, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Layout setup
        setLayout(new BorderLayout());

        // ===== Top Panel (Inputs) =====
        JPanel inputPanel = new JPanel(new GridLayout(5, 2, 10, 10));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Add Account"));
        inputPanel.add(new JLabel("Name:"));
        nameField = new JTextField();
        inputPanel.add(nameField);

        inputPanel.add(new JLabel("Balance:"));
        balanceField = new JTextField();
        inputPanel.add(balanceField);

        inputPanel.add(new JLabel("Withdraw Limit:"));
        limitField = new JTextField();
        inputPanel.add(limitField);

        inputPanel.add(new JLabel("Trade License (for Current Account):"));
        tradeField = new JTextField();
        inputPanel.add(tradeField);

        JButton addSavingsBtn = new JButton("Add Savings");
        JButton addCurrentBtn = new JButton("Add Current");
        inputPanel.add(addSavingsBtn);
        inputPanel.add(addCurrentBtn);

        // ===== Center Panel (Account List) =====
        accountListModel = new DefaultListModel<>();
        accountList = new JList<>(accountListModel);
        JScrollPane listScroll = new JScrollPane(accountList);
        listScroll.setBorder(BorderFactory.createTitledBorder("Accounts"));

        // ===== Bottom Panel (Actions) =====
        JPanel actionPanel = new JPanel();
        JButton depositBtn = new JButton("Deposit");
        JButton withdrawBtn = new JButton("Withdraw");
        JButton refreshBtn = new JButton("Show All");
        actionPanel.add(depositBtn);
        actionPanel.add(withdrawBtn);
        actionPanel.add(refreshBtn);

        // ===== Add panels to frame =====
        add(inputPanel, BorderLayout.NORTH);
        add(listScroll, BorderLayout.CENTER);
        add(actionPanel, BorderLayout.SOUTH);

        // ===== Button Actions =====
        addSavingsBtn.addActionListener(e -> addSavingsAccount());
        addCurrentBtn.addActionListener(e -> addCurrentAccount());
        depositBtn.addActionListener(e -> depositMoney());
        withdrawBtn.addActionListener(e -> withdrawMoney());
        refreshBtn.addActionListener(e -> refreshList());
    }

    // ===== Methods =====
    private void addSavingsAccount() {
        try {
            String name = nameField.getText();
            double bal = Double.parseDouble(balanceField.getText());
            double limit = Double.parseDouble(limitField.getText());
            bank.addAccount(name, bal, limit);
            JOptionPane.showMessageDialog(this, "Savings Account Added!");
            refreshList();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Invalid input!");
        }
    }

    private void addCurrentAccount() {
        try {
            String name = nameField.getText();
            double bal = Double.parseDouble(balanceField.getText());
            String license = tradeField.getText();
            bank.addAccount(name, bal, license);
            JOptionPane.showMessageDialog(this, "Current Account Added!");
            refreshList();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Invalid input!");
        }
    }

    private void depositMoney() {
        try {
            String accNum = JOptionPane.showInputDialog("Enter Account Number:");
            double amt = Double.parseDouble(JOptionPane.showInputDialog("Enter amount:"));
            bank.deposit(accNum, amt);
            JOptionPane.showMessageDialog(this, "Deposited Successfully!");
            refreshList();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    private void withdrawMoney() {
        try {
            String accNum = JOptionPane.showInputDialog("Enter Account Number:");
            double amt = Double.parseDouble(JOptionPane.showInputDialog("Enter amount:"));
            bank.withdraw(accNum, amt);
            JOptionPane.showMessageDialog(this, "Withdrawn Successfully!");
            refreshList();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    private void refreshList() {
        accountListModel.clear();
        for (BankAccount acc : bank.getAccounts()) {
            if (acc == null) break;
            accountListModel.addElement(acc.toString());
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new BankFrame().setVisible(true);
        });
    }
}
