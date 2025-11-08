import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.swing.*;

public class AmountPanel extends JPanel implements ActionListener {
    JLabel textLabel;
    JTextField digitField;
    JTextField digitFieldWithdraw;
    JButton key1;
    JButton key2;
    JButton key3;
    JButton key4;
    JButton key5;
    JButton key6;
    JButton key7;
    JButton key8;
    JButton key9;
    JButton keyDot;
    JButton key0;
    JButton keyDel;
    JButton depositButton;
    JButton withdrawButton;
    Double valueToDeposit;
    Double valueToWithdraw;
    GridBagConstraints gbc;

    AmountPanel() {
        this.setLayout(new GridBagLayout());
        this.setPreferredSize(new Dimension(400, 300));
        gbc = new GridBagConstraints();

        gbc.insets = new Insets(10, 10, 10, 10);

        gbc.gridx = 0;
        gbc.gridy = 0;

        textLabel = new JLabel("Sample Text");
        this.add(textLabel, gbc);

        digitField = new JTextField("0");
        digitField.setPreferredSize(new Dimension(350, 60));

        digitFieldWithdraw = new JTextField("0");
        digitFieldWithdraw.setPreferredSize(new Dimension(350, 60));

        gbc.gridx = 0;
        gbc.gridy = 2;
        JPanel keyPad = new JPanel();
        keyPad.setLayout(new GridLayout(4, 3, 10, 10));

        key1 = new JButton("1");
        key2 = new JButton("2");
        key3 = new JButton("3");
        key4 = new JButton("4");
        key5 = new JButton("5");
        key6 = new JButton("6");
        key7 = new JButton("7");
        key8 = new JButton("8");
        key9 = new JButton("9");
        keyDot = new JButton(".");
        key0 = new JButton("0");
        keyDel = new JButton("DEL");

        JButton[] buttons = { key1, key2, key3, key4, key5, key6, key7, key8, key9, keyDot, key0, keyDel };

        for (int i = 0; i < buttons.length; i++) {
            buttons[i].addActionListener(this);
            keyPad.add(buttons[i]);
        }
        this.add(keyPad, gbc);

        depositButton = new JButton("Deposit");
        depositButton.addActionListener(this);

        withdrawButton = new JButton("Withdraw");
        withdrawButton.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == key1) {
            digitField.setText(digitField.getText() + "1");
            digitFieldWithdraw.setText(digitFieldWithdraw.getText() + "1");
        } else if (e.getSource() == key2) {
            digitField.setText(digitField.getText() + "2");
            digitFieldWithdraw.setText(digitFieldWithdraw.getText() + "2");
        } else if (e.getSource() == key3) {
            digitField.setText(digitField.getText() + "3");
            digitFieldWithdraw.setText(digitFieldWithdraw.getText() + "3");
        } else if (e.getSource() == key4) {
            digitField.setText(digitField.getText() + "4");
            digitFieldWithdraw.setText(digitFieldWithdraw.getText() + "4");
        } else if (e.getSource() == key5) {
            digitField.setText(digitField.getText() + "5");
            digitFieldWithdraw.setText(digitFieldWithdraw.getText() + "5");
        } else if (e.getSource() == key6) {
            digitField.setText(digitField.getText() + "6");
            digitFieldWithdraw.setText(digitFieldWithdraw.getText() + "6");
        } else if (e.getSource() == key7) {
            digitField.setText(digitField.getText() + "7");
            digitFieldWithdraw.setText(digitFieldWithdraw.getText() + "7");
        } else if (e.getSource() == key8) {
            digitField.setText(digitField.getText() + "8");
            digitFieldWithdraw.setText(digitFieldWithdraw.getText() + "8");
        } else if (e.getSource() == key9) {
            digitField.setText(digitField.getText() + "9");
            digitFieldWithdraw.setText(digitFieldWithdraw.getText() + "9");
        } else if (e.getSource() == keyDot) {
            digitField.setText(digitField.getText() + ".");
            digitFieldWithdraw.setText(digitFieldWithdraw.getText() + ".");
        } else if (e.getSource() == key0) {
            digitField.setText(digitField.getText() + "0");
            digitFieldWithdraw.setText(digitFieldWithdraw.getText() + "0");
        } else if (e.getSource() == keyDel) {
            digitField.setText(digitField.getText().substring(0, digitField.getText().length() - 1));
            digitFieldWithdraw
                    .setText(digitFieldWithdraw.getText().substring(0, digitFieldWithdraw.getText().length() - 1));
        } else if (e.getSource() == depositButton) {
            int confirmDeposit = JOptionPane.showConfirmDialog(null, "Are you sure you want to deposit this amount?",
                    "Deposit Confirmation", JOptionPane.YES_NO_OPTION);
            if (confirmDeposit == JOptionPane.YES_OPTION) {
                valueToDeposit = Double.parseDouble(digitField.getText());
                Double balance = Double.parseDouble(GlobalValues.previousUserBalance);
                balance += valueToDeposit;
                GlobalValues.currentUserBalance = Double.toString(balance);

                String userEmail = GlobalValues.currentEmail;
                String userName = GlobalValues.currentUser;
                String userPassword = GlobalValues.currentPassword;
                String userPrevBalance = GlobalValues.previousUserBalance;
                String userBalance = GlobalValues.currentUserBalance;

                String target = userEmail + ";" + userName + ";" + userPassword + ";" + userPrevBalance;
                String replacement = userEmail + ";" + userName + ";" + userPassword + ";" + userBalance;
                List<String> lines = new ArrayList<>();
                try (BufferedReader reader = new BufferedReader(
                        new FileReader("/home/miguel/Documents/projects/ATM/database.txt"))) {

                    String line;

                    while ((line = reader.readLine()) != null) {
                        if (line.contains(target)) {
                            line = line.replace(target, replacement);
                        }
                        lines.add(line);
                    }
                } catch (IOException exception) {
                    exception.printStackTrace();
                }

                try (BufferedWriter writer = new BufferedWriter(
                        new FileWriter("/home/miguel/Documents/projects/ATM/database.txt"))) {
                    for (String line : lines) {
                        writer.write(line);
                        writer.newLine();
                    }
                    JOptionPane.showMessageDialog(null, "Amount was added to your account successfully",
                            "Deposit Success",
                            JOptionPane.INFORMATION_MESSAGE);
                    DepositFrame.instance.disposeDepositFrame();

                    new UserFrame();
                } catch (IOException exception1) {
                    exception1.printStackTrace();
                }
            }
        } else if (e.getSource() == withdrawButton) {
            int confirmWithdraw = JOptionPane.showConfirmDialog(null, "Are you sure to withdraw this amount?",
                    "Withdraw Confirmation",
                    JOptionPane.YES_NO_OPTION);
            if (confirmWithdraw == JOptionPane.YES_OPTION) {
                valueToWithdraw = Double.parseDouble(digitFieldWithdraw.getText());
                Double balance = Double.parseDouble(GlobalValues.previousUserBalance);

                if (valueToWithdraw > balance) {
                    JOptionPane.showMessageDialog(null,
                            "There is not enough balance in your account to withdraw that amount",
                            "Insufficient Balance",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }
                balance -= valueToWithdraw;
                GlobalValues.currentUserBalance = Double.toString(balance);
                String userEmail = GlobalValues.currentEmail;
                String userName = GlobalValues.currentUser;
                String userPassword = GlobalValues.currentPassword;
                String userPrevBalance = GlobalValues.previousUserBalance;
                String userBalance = GlobalValues.currentUserBalance;

                String target = userEmail + ";" + userName + ";" + userPassword + ";" + userPrevBalance;
                String replacement = userEmail + ";" + userName + ";" + userPassword + ";" + userBalance;
                List<String> lines = new ArrayList<>();
                try (BufferedReader reader = new BufferedReader(
                        new FileReader("/home/miguel/Documents/projects/ATM/database.txt"))) {

                    String line;

                    while ((line = reader.readLine()) != null) {
                        if (line.contains(target)) {
                            line = line.replace(target, replacement);
                        }
                        lines.add(line);
                    }
                } catch (IOException exception) {
                    exception.printStackTrace();
                }

                try (BufferedWriter writer = new BufferedWriter(
                        new FileWriter("/home/miguel/Documents/projects/ATM/database.txt"))) {
                    for (String line : lines) {
                        writer.write(line);
                        writer.newLine();
                    }
                    JOptionPane.showMessageDialog(null, "Amount was withdrawn from your account successfully",
                            "Withdraw Success",
                            JOptionPane.INFORMATION_MESSAGE);
                    WithdrawFrame.instance.disposeWithdrawFrame();

                    new UserFrame();
                } catch (IOException exception1) {
                    exception1.printStackTrace();
                }
            }
        }
    }

}
