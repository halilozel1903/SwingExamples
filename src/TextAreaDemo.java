import java.awt.*;
import javax.swing.*;

/** Adds the text of a field to a text area. */
class TextAreaDemo extends JPanel {
    final JTextField field = new JTextField();
    final JTextArea area = new JTextArea(8, 32);

    TextAreaDemo() {
        super(new BorderLayout(8, 8));
        area.setEditable(false);
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        // A text field sends an action event when the user presses Enter.
        field.addActionListener(event -> {
            area.append(field.getText() + "\n");
            field.setText("");
        });
        add(field, BorderLayout.NORTH);
        add(new JScrollPane(area));
    }

    public static void main(String[] args) {
        // Swing components may only be used on the event dispatch thread.
        SwingUtilities.invokeLater(() -> Demo.show("Text Area", new TextAreaDemo()));
    }
}
