import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JPanel;

public class MenuPanel extends JPanel implements ActionListener {
    JButton deposit;
    JButton withdraw;
    JButton exit;

    MenuPanel() {
        this.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();

        gbc.insets = new Insets(10, 10, 10, 10);

        gbc.gridx = 0;
        gbc.gridy = 1;
        deposit = new JButton("Deposit");
        deposit.addActionListener(this);
        this.add(deposit, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        withdraw = new JButton("Withdraw");
        withdraw.addActionListener(this);
        this.add(withdraw, gbc);

        gbc.gridx = 0;
        gbc.gridy = 3;
        exit = new JButton("Exit");
        exit.addActionListener(this);
        this.add(exit, gbc);

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == deposit) {
            UserFrame.instance.disposeUserFrame();
            new DepositFrame();
        } else if (e.getSource() == withdraw) {
            UserFrame.instance.disposeUserFrame();
            new WithdrawFrame();
        } else if (e.getSource() == exit) {
            System.exit(0);
        }
    }
}
