import javax.swing.*;
import java.awt.*;

class MainFrame extends JFrame {

    public MainFrame() {

        this.setVisible(true);
        this.setSize(900, 700);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLayout(new GridLayout(1, 2));
        this.setTitle("RVI");

        ImageIcon logo = new ImageIcon("logo.png");
        this.setIconImage(logo.getImage());

    }

}
