import java.awt.*;
import javax.swing.*;

/** Calculates statistics of a frequency table with a class width of 4. */
class StatisticsDemo extends JPanel {
    static final double[] MIDPOINTS = {2, 6, 10, 14, 18};
    static final double[] FREQUENCIES = {5, 15, 10, 6, 4};
    private static final double WIDTH = 4;

    StatisticsDemo() {
        super(new BorderLayout(8, 8));
        var rows = new Object[MIDPOINTS.length][];
        for (int i = 0; i < rows.length; i++) {
            rows[i] = new Object[] {
                "%.0f to %.0f".formatted(MIDPOINTS[i] - WIDTH / 2, MIDPOINTS[i] + WIDTH / 2), FREQUENCIES[i]
            };
        }
        var table = new JTable(rows, new Object[] {"Class", "Frequency"});
        table.setPreferredScrollableViewportSize(new Dimension(400, 90));
        add(new JScrollPane(table));

        double mean = mean();
        double deviation = standardDeviation();
        add(Demo.form(
                "Mean", value("%.2f".formatted(mean)),
                "Standard deviation", value("%.2f".formatted(deviation)),
                "Coefficient of variation", value("%.1f%%".formatted(deviation / mean * 100)),
                "Mode", value("%.2f".formatted(mode()))), BorderLayout.SOUTH);
    }

    private static JLabel value(String text) {
        return new JLabel(text, SwingConstants.RIGHT);
    }

    static double mean() {
        double sum = 0;
        for (int i = 0; i < MIDPOINTS.length; i++) sum += FREQUENCIES[i] * MIDPOINTS[i];
        return sum / count();
    }

    static double standardDeviation() {
        double mean = mean();
        double sum = 0;
        for (int i = 0; i < MIDPOINTS.length; i++) sum += FREQUENCIES[i] * Math.pow(MIDPOINTS[i] - mean, 2);
        return Math.sqrt(sum / count());
    }

    /** The mode of grouped data, estimated within the class with the highest frequency. */
    static double mode() {
        int top = 0;
        for (int i = 1; i < FREQUENCIES.length; i++) if (FREQUENCIES[i] > FREQUENCIES[top]) top = i;
        double before = top == 0 ? 0 : FREQUENCIES[top - 1];
        double after = top == FREQUENCIES.length - 1 ? 0 : FREQUENCIES[top + 1];
        double rise = FREQUENCIES[top] - before;
        double fall = FREQUENCIES[top] - after;
        return MIDPOINTS[top] - WIDTH / 2 + rise / (rise + fall) * WIDTH;
    }

    private static double count() {
        double sum = 0;
        for (double frequency : FREQUENCIES) sum += frequency;
        return sum;
    }

    public static void main(String[] args) {
        // Swing components may only be used on the event dispatch thread.
        SwingUtilities.invokeLater(() -> Demo.show("Statistics", new StatisticsDemo()));
    }
}
