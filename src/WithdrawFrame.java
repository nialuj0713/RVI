public class WithdrawFrame extends MainFrame {
    static WithdrawFrame instance;

    WithdrawFrame() {
        instance = this;
        this.add(new UserPanel());
        this.add(new WithdrawPanel());
    }

    void disposeWithdrawFrame() {
        this.dispose();
    }
}
