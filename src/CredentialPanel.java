import javax.swing.*;
import java.awt.*;

public class CredentialPanel extends JPanel {
    JLabel label;
    JPanel textFieldPanel;
    JTextField textField1;
    JTextField textField2;

    CredentialPanel() {
        this.setLayout(new BorderLayout(0, 40));
        label = new JLabel();
        label.setText("THIS IS A SAMPLE TEXT");
        label.setForeground(new Color(160, 99, 23));
        label.setFont(new Font("Calibri", Font.BOLD, 30));
        label.setOpaque(true);
        label.setVerticalAlignment(JLabel.CENTER);
        label.setHorizontalAlignment(JLabel.CENTER);

        textFieldPanel = new JPanel();

        textField1 = new JTextField();

        textField1.setPreferredSize(new Dimension(400, 60));

        this.add(label, BorderLayout.NORTH);
        textFieldPanel.add(textField1);

        textField2 = new JTextField();

        textField2.setPreferredSize(new Dimension(400, 60));

        textFieldPanel.add(textField2);

        this.add(textFieldPanel, BorderLayout.CENTER);

    }
}
