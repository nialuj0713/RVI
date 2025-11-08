public class DepositFrame extends MainFrame {
    static DepositFrame instance;

    DepositFrame() {
        instance = this;
        this.add(new UserPanel());
        this.add(new DepositPanel());
    }

    void disposeDepositFrame() {
        this.dispose();
    }

}
