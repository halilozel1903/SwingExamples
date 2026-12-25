import java.awt.*;
import javax.swing.*;

/** Checks a user name and a password, and shows next to the fields what is wrong. */
class LoginDemo extends JPanel {
    // Only for this example. A real app never has a password in its code.
    private static final String USER = "demo";
    private static final String PASSWORD = "swing";

    final JTextField userField = new JTextField(16);
    final JPasswordField passwordField = new JPasswordField(16);
    final JButton loginButton = new JButton("Log in");
    final JLabel result = new JLabel("Use demo and swing.");

    LoginDemo() {
        super(new BorderLayout(8, 8));
        loginButton.addActionListener(event -> logIn());
        // Enter in the password field does the same as the button.
        passwordField.addActionListener(event -> logIn());
        add(Demo.form("User name", userField, "Password", passwordField, "", loginButton));
        add(result, BorderLayout.SOUTH);
    }

    private void logIn() {
        boolean isCorrect = userField.getText().trim().equals(USER)
                && new String(passwordField.getPassword()).equals(PASSWORD);
        result.setForeground(isCorrect ? new Color(0x1B7F3B) : new Color(0xB3261E));
        result.setText(isCorrect ? "Welcome, " + USER + "!" : "The user name or the password is wrong.");
    }

    public static void main(String[] args) {
        // Swing components may only be used on the event dispatch thread.
        SwingUtilities.invokeLater(() -> Demo.show("Login", new LoginDemo()));
    }
}
