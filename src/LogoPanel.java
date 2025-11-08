import javax.swing.*;
import java.awt.*;
// import javax.swing.border.Border;

public class LogoPanel extends JPanel {
    LogoPanel() {
        JLabel labelImage = new JLabel();
        this.setLayout(new GridLayout(1, 1));
        this.setPreferredSize(new Dimension(850, 650));

        ImageIcon logo = new ImageIcon("logo.png");
        labelImage.setIcon(logo);
        labelImage.setOpaque(true);
        labelImage.setBackground(new Color(30, 30, 30));
        labelImage.setHorizontalAlignment(JLabel.CENTER);
        labelImage.setVerticalAlignment(JLabel.CENTER);
        this.add(labelImage);
        /*
         * JLabel labelText = new JLabel();
         * labelText.setText("RVI");
         * labelText.setFont(new Font("SansSerif", Font.BOLD, 70));
         * labelText.setOpaque(true);
         * labelText.setBackground(Color.orange);
         * labelText.setHorizontalAlignment(JLabel.CENTER);
         * labelText.setVerticalAlignment(JLabel.TOP);
         * this.add(labelText);
         */

        // Border border = BorderFactory.createLineBorder(Color.blue, 5);
        // this.setBorder(border);

    }

}
