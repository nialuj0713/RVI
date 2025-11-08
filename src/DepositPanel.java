
public class DepositPanel extends AmountPanel {

    DepositPanel() {
        this.textLabel.setText("Deposit Amount");

        gbc.gridx = 0;
        gbc.gridy = 1;

        this.add(this.digitField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 3;
        this.add(this.depositButton, gbc);
    }
}
