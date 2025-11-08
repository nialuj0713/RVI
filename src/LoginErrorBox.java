import javax.swing.*;

public class LoginErrorBox extends JOptionPane {
    LoginErrorBox() {
        showMessageDialog(null, "This login info is not found.", "Login Error", JOptionPane.ERROR_MESSAGE);
    }
}
