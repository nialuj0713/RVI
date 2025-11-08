
public class WithdrawPanel extends AmountPanel {
    WithdrawPanel() {
        this.textLabel.setText("Withdraw Amount");

        gbc.gridx = 0;
        gbc.gridy = 1;
        this.add(this.digitFieldWithdraw, gbc);

        gbc.gridx = 0;
        gbc.gridy = 3;
        this.add(this.withdrawButton, gbc);
    }
}
