import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.*;

/** Reacts to entering, leaving, moving and clicking with the mouse. */
class MouseListenerDemo extends JPanel {
    final JLabel area = new JLabel("Move the mouse here and click", SwingConstants.CENTER);
    final JLabel position = new JLabel(" ");
    private int clicks;

    MouseListenerDemo() {
        super(new BorderLayout(8, 8));
        area.setPreferredSize(new Dimension(400, 160));
        area.setOpaque(true);
        area.setBackground(Color.LIGHT_GRAY);

        // MouseAdapter has empty methods for all events, so only override what you need.
        var listener = new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent event) {
                area.setBackground(new Color(0xCFE8FC));
            }

            @Override
            public void mouseExited(MouseEvent event) {
                area.setBackground(Color.LIGHT_GRAY);
                position.setText(" ");
            }

            @Override
            public void mouseMoved(MouseEvent event) {
                position.setText("Position: %d, %d".formatted(event.getX(), event.getY()));
            }

            @Override
            public void mousePressed(MouseEvent event) {
                clicks++;
                area.setText("Clicks: " + clicks);
            }
        };
        area.addMouseListener(listener);
        area.addMouseMotionListener(listener);
        add(area);
        add(position, BorderLayout.SOUTH);
    }

    public static void main(String[] args) {
        // Swing components may only be used on the event dispatch thread.
        SwingUtilities.invokeLater(() -> Demo.show("Mouse Listener", new MouseListenerDemo()));
    }
}
