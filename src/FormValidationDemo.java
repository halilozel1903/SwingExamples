import java.awt.*;
import java.util.regex.Pattern;
import javax.swing.*;

/** Checks a name and an email address before saving. */
class FormValidationDemo extends JPanel {
    // Good enough to catch typing mistakes. Only a sent message shows whether an address exists.
    private static final Pattern EMAIL = Pattern.compile("[^\\s@]+@[^\\s@.]+(\\.[^\\s@.]+)+");

    final JTextField nameField = new JTextField(20);
    final JTextField emailField = new JTextField(20);
    final JButton saveButton = new JButton("Save");
    final JLabel result = new JLabel(" ");

    FormValidationDemo() {
        super(new BorderLayout(8, 8));
        saveButton.addActionListener(event -> save());
        add(Demo.form("Name", nameField, "Email", emailField, "", saveButton));
        add(result, BorderLayout.SOUTH);
    }

    private void save() {
        String name = nameField.getText().trim();
        if (name.isEmpty()) {
            showError("Enter a name.", nameField);
        } else if (!isValidEmail(emailField.getText().trim())) {
            showError("Enter an email address, such as name@example.com.", emailField);
        } else {
            result.setForeground(new Color(0x1B7F3B));
            result.setText("Saved " + name + ".");
        }
    }

    private void showError(String message, JTextField field) {
        result.setForeground(new Color(0xB3261E));
        result.setText(message);
        field.requestFocusInWindow();
    }

    static boolean isValidEmail(String email) {
        return EMAIL.matcher(email).matches();
    }

    public static void main(String[] args) {
        // Swing components may only be used on the event dispatch thread.
        SwingUtilities.invokeLater(() -> Demo.show("Form Validation", new FormValidationDemo()));
    }
}
