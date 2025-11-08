import java.awt.BorderLayout;

public class RootFrame extends MainFrame {
    static RootFrame instance;

    RootFrame() {
        instance = this;
        LogoPanel logoPanel = new LogoPanel();
        // AuthenticationPanel authenticationPanel = new AuthenticationPanel();
        LeftPanel leftPanel = new LeftPanel();
        RightPanel rightPanel = new RightPanel();
        leftPanel.add(logoPanel);
        this.add(leftPanel);

        rightPanel.add(new AuthenticationPanel(), BorderLayout.CENTER);
        this.add(rightPanel);

        this.revalidate();
        this.repaint();
    }

    void disposeRootFrame() {
        this.dispose();
    }
}
