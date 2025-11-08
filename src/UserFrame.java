
public class UserFrame extends MainFrame {
    static UserFrame instance;

    UserFrame() {
        instance = this;
        this.add(new UserPanel());
        RightPanel rightPanel = new RightPanel();
        rightPanel.add(new MenuPanel());
        LeftPanel leftPanel = new LeftPanel();
        leftPanel.add(new UserPanel());
        this.add(rightPanel);
    }

    void disposeUserFrame() {
        this.dispose();
    }
}
