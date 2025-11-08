import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class AuthenticationPanel extends CredentialPanel implements ActionListener {
    JButton loginButton;
    JButton signupButton;

    AuthenticationPanel() {
        JPanel buttonsPanel = new JPanel();
        buttonsPanel.setLayout(new GridLayout(1, 2, 20, 0));

        loginButton = new JButton("Login");
        loginButton.addActionListener(this);
        signupButton = new JButton("Sign Up");
        signupButton.addActionListener(this);

        buttonsPanel.add(loginButton);
        buttonsPanel.add(signupButton);

        this.add(buttonsPanel, BorderLayout.SOUTH);

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        MockDatabase mockDatabase = new MockDatabase();
        mockDatabase.showDatabase();
        if (e.getSource() == loginButton) {
            System.out.println(mockDatabase.database.containsKey(textField1.getText()));
            System.out.println(mockDatabase.database.get(textField1.getText()));
            System.out.println(mockDatabase.database.get("julian@gmail.com"));
            System.out.println(textField1.getText());
            if (textField1.getText().length() == 0) {
                new LoginErrorBox();
            } else if ((mockDatabase.database.containsKey(textField1.getText()) == false)
                    || (mockDatabase.database.get(textField1.getText())[1].equals(textField2.getText()) == false)) {
                new LoginErrorBox();
            } else {
                System.out.println("Logged in successfully");
                GlobalValues.currentEmail = textField1.getText().trim();
                GlobalValues.currentPassword = textField2.getText().trim();
                GlobalValues.currentUser = mockDatabase.database.get(textField1.getText())[0].trim();
                GlobalValues.previousUserBalance = mockDatabase.database.get(textField1.getText())[2].trim();
                RootFrame.instance.disposeRootFrame();
                new UserFrame();
                System.out.println(GlobalValues.currentUser);
                System.out.println(GlobalValues.currentUserBalance);

            }
        } else if (e.getSource() == signupButton) {
            RootFrame.instance.disposeRootFrame();
            new SignupFrame();
        }
    }
}
