import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class SignupPanel extends JPanel implements ActionListener {
    AmountPanel balanceCalculator;
    JButton signupButton;
    JTextField emailTextField;
    JTextField nameTextField;
    JTextField passwordTextField;

    SignupPanel() {
        this.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();

        gbc.insets = new Insets(10, 10, 10, 10);

        gbc.gridx = 0;
        gbc.gridy = 0;
        JLabel labelText = new JLabel("Sign up");
        this.add(labelText, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        emailTextField = new JTextField("Email:");
        emailTextField.setForeground(Color.gray);
        emailTextField.setPreferredSize(new Dimension(400, 60));
        emailTextField.addFocusListener(new FocusListener() {

            @Override
            public void focusGained(FocusEvent e) {
                if (emailTextField.getText().equals("Email:")) {
                    emailTextField.setText("");
                    emailTextField.setForeground(Color.BLACK);
                }
            }

            @Override
            public void focusLost(FocusEvent e) {
                if (emailTextField.getText().isEmpty()) {
                    emailTextField.setForeground(Color.GRAY);
                    emailTextField.setText("Email:");
                }
            }

        });
        this.add(emailTextField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        nameTextField = new JTextField("Name:");
        nameTextField.setForeground(Color.gray);
        nameTextField.setPreferredSize(new Dimension(400, 60));
        nameTextField.addFocusListener(new FocusListener() {

            @Override
            public void focusGained(FocusEvent e) {
                if (nameTextField.getText().equals("Name:")) {
                    nameTextField.setText("");
                    nameTextField.setForeground(Color.BLACK);
                }
            }

            @Override
            public void focusLost(FocusEvent e) {
                if (nameTextField.getText().isEmpty()) {
                    nameTextField.setForeground(Color.GRAY);
                    nameTextField.setText("Name:");
                }
            }

        });

        this.add(nameTextField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 3;
        passwordTextField = new JTextField("Password:");
        passwordTextField.setForeground(Color.gray);
        passwordTextField.setPreferredSize(new Dimension(400, 60));
        passwordTextField.addFocusListener(new FocusListener() {

            @Override
            public void focusGained(FocusEvent e) {
                if (passwordTextField.getText().equals("Password:")) {
                    passwordTextField.setText("");
                    passwordTextField.setForeground(Color.BLACK);
                }
            }

            @Override
            public void focusLost(FocusEvent e) {
                if (passwordTextField.getText().isEmpty()) {
                    passwordTextField.setForeground(Color.GRAY);
                    passwordTextField.setText("Password:");
                }
            }

        });

        this.add(passwordTextField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 4;
        balanceCalculator = new AmountPanel();

        this.add(balanceCalculator, gbc);

        gbc.gridx = 0;
        gbc.gridy = 5;
        signupButton = new JButton("Sign Up");
        signupButton.addActionListener(this);
        this.add(signupButton, gbc);

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == signupButton) {
            String signupEmail = emailTextField.getText().trim();
            String signupName = nameTextField.getText().trim();
            String signupPassword = passwordTextField.getText().trim();
            String signupBalance = balanceCalculator.digitField.getText().trim();

            if (signupEmail.length() == 0 || signupName.length() == 0 || signupPassword.length() == 0
                    || signupBalance.length() == 0) {
                JOptionPane.showMessageDialog(null, "Fields should not be left empty", "Empty Field Spotted",
                        JOptionPane.WARNING_MESSAGE);
                return;
            }

            int signupConfirmation = JOptionPane.showConfirmDialog(null, "Sign up with these credentials?",
                    "Sign up Confirmation", JOptionPane.YES_NO_OPTION);

            if (signupConfirmation == JOptionPane.YES_OPTION) {

                try (PrintWriter out = new PrintWriter(
                        new FileWriter("/home/miguel/Documents/projects/ATM/database.txt", true))) {
                    out.println(signupEmail + ";" + signupName + ";" + signupPassword + ";" + signupBalance);
                    JOptionPane.showMessageDialog(null, "Account created. Proceed to sign in.", "Sign up Success",
                            JOptionPane.INFORMATION_MESSAGE);

                    SignupFrame.instance.disposeSignupFrame();
                    new RootFrame();
                } catch (IOException exception) {
                    exception.printStackTrace();
                }
            }
        }
    }

}
