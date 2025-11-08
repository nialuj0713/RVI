public class SignupFrame extends MainFrame {
    static SignupFrame instance;

    SignupFrame() {
        instance = this;
        this.add(new LogoPanel());
        this.add(new SignupPanel());
    }

    void disposeSignupFrame() {
        this.dispose();
    }
}
