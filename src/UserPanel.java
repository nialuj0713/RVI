import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.Image;

import javax.swing.ImageIcon;
import javax.swing.JLabel;

public class UserPanel extends LeftPanel {
    UserPanel() {

        String balance;

        if (GlobalValues.currentUserBalance == null) {
            balance = GlobalValues.previousUserBalance;
        } else {
            balance = GlobalValues.currentUserBalance;
        }

        this.setLayout(new BorderLayout());
        ImageIcon originalUserLogo = new ImageIcon("profile.png");
        Image userLogo = originalUserLogo.getImage().getScaledInstance(300, 255, Image.SCALE_SMOOTH);
        JLabel profileLabel = new JLabel();
        profileLabel.setOpaque(true);
        profileLabel.setIcon(new ImageIcon(userLogo));
        this.add(profileLabel, BorderLayout.NORTH);

        JLabel userLabel = new JLabel();
        userLabel.setText(GlobalValues.currentUser);
        userLabel.setOpaque(true);
        userLabel.setFont(new Font("Calibri", Font.BOLD, 50));
        this.add(userLabel, BorderLayout.CENTER);

        JLabel balanceLabel = new JLabel();
        balanceLabel.setText("Balance: " + balance);
        balanceLabel.setOpaque(true);
        balanceLabel.setFont(new Font("Calibri", Font.BOLD, 50));
        this.add(balanceLabel, BorderLayout.SOUTH);

    }
}
