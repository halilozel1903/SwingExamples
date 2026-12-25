import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import javax.swing.*;

/** Shows the last key, and binds a shortcut that works in the whole window. */
class KeyListenerDemo extends JPanel {
    final JTextField field = new JTextField(24);
    final JLabel lastKey = new JLabel("Press a key in the field.");

    KeyListenerDemo() {
        super(new BorderLayout(8, 8));
        field.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent event) {
                lastKey.setText("Last key: " + KeyEvent.getKeyText(event.getKeyCode()));
            }
        });

        // Use a key binding for shortcuts: a key listener only works while its component has the focus.
        var clear = KeyStroke.getKeyStroke(KeyEvent.VK_ESCAPE, 0);
        getInputMap(WHEN_IN_FOCUSED_WINDOW).put(clear, "clear");
        getActionMap().put("clear", new AbstractAction() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent event) {
                field.setText("");
            }
        });
        add(field, BorderLayout.NORTH);
        add(lastKey);
        add(new JLabel("Escape clears the field."), BorderLayout.SOUTH);
    }

    public static void main(String[] args) {
        // Swing components may only be used on the event dispatch thread.
        SwingUtilities.invokeLater(() -> Demo.show("Key Listener", new KeyListenerDemo()));
    }
}
