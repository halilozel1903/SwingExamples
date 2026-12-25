import java.awt.*;
import javax.swing.*;

/** Puts the panel of an example in a window. */
final class Demo {
    private Demo() {}

    static JFrame show(String title, JPanel content) {
        var frame = new JFrame(title);
        frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        content.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));
        frame.setContentPane(content);
        frame.setMinimumSize(new Dimension(440, 200));
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
        return frame;
    }

    /** A panel with two columns: labels and their fields. */
    static JPanel form(Object... labelsAndFields) {
        var panel = new JPanel(new GridBagLayout());
        var constraints = new GridBagConstraints();
        constraints.insets = new Insets(4, 4, 4, 4);
        constraints.fill = GridBagConstraints.HORIZONTAL;
        for (int i = 0; i < labelsAndFields.length; i += 2) {
            var field = (JComponent) labelsAndFields[i + 1];
            var label = new JLabel((String) labelsAndFields[i]);
            label.setLabelFor(field);
            constraints.gridy = i / 2;
            constraints.weightx = 0;
            panel.add(label, constraints);
            constraints.weightx = 1;
            panel.add(field, constraints);
        }
        return panel;
    }
}
