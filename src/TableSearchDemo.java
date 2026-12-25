import java.awt.*;
import java.util.regex.Pattern;
import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;

/** Filters a table while the user types. Click a column header to sort. */
class TableSearchDemo extends JPanel {
    private static final Object[][] LANGUAGES = {
        {"Java", "James Gosling", 1995},
        {"Kotlin", "JetBrains", 2011},
        {"Swift", "Apple", 2014},
        {"Python", "Guido van Rossum", 1991},
        {"C#", "Microsoft", 2000},
        {"Go", "Google", 2009},
    };

    final JTextField searchField = new JTextField();
    final JTable table;

    TableSearchDemo() {
        super(new BorderLayout(8, 8));
        var model = new DefaultTableModel(LANGUAGES, new Object[] {"Language", "Created by", "Year"}) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }

            // Without this the years would be sorted as text.
            @Override
            public Class<?> getColumnClass(int column) {
                return getValueAt(0, column).getClass();
            }
        };
        table = new JTable(model);
        table.setPreferredScrollableViewportSize(new Dimension(400, 120));
        var sorter = new TableRowSorter<>(model);
        table.setRowSorter(sorter);

        searchField.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent event) {
                filter();
            }

            @Override
            public void removeUpdate(DocumentEvent event) {
                filter();
            }

            @Override
            public void changedUpdate(DocumentEvent event) {
                filter();
            }

            private void filter() {
                // quote makes characters such as # and + plain text in the pattern.
                sorter.setRowFilter(RowFilter.regexFilter("(?iu)" + Pattern.quote(searchField.getText().trim())));
            }
        });
        add(Demo.form("Search", searchField), BorderLayout.NORTH);
        add(new JScrollPane(table));
    }

    public static void main(String[] args) {
        // Swing components may only be used on the event dispatch thread.
        SwingUtilities.invokeLater(() -> Demo.show("Table Search", new TableSearchDemo()));
    }
}
