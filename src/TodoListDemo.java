import java.awt.*;
import javax.swing.*;

/** Adds tasks to a list and removes them. */
class TodoListDemo extends JPanel {
    final DefaultListModel<String> tasks = new DefaultListModel<>();
    final JList<String> list = new JList<>(tasks);
    final JTextField input = new JTextField();
    final JButton addButton = new JButton("Add");
    final JButton removeButton = new JButton("Remove selected");

    TodoListDemo() {
        super(new BorderLayout(8, 8));
        addButton.addActionListener(event -> addTask());
        input.addActionListener(event -> addTask());
        removeButton.addActionListener(event -> removeSelected());
        // There is nothing to remove until a task is selected.
        removeButton.setEnabled(false);
        list.addListSelectionListener(event -> removeButton.setEnabled(!list.isSelectionEmpty()));

        var buttons = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        buttons.add(addButton);
        buttons.add(Box.createHorizontalStrut(8));
        buttons.add(removeButton);
        add(input, BorderLayout.NORTH);
        add(new JScrollPane(list));
        add(buttons, BorderLayout.SOUTH);
    }

    private void addTask() {
        String task = input.getText().trim();
        if (!task.isEmpty()) tasks.addElement(task);
        input.setText("");
        input.requestFocusInWindow();
    }

    private void removeSelected() {
        // From the end, because removing a task moves the ones after it.
        int[] selected = list.getSelectedIndices();
        for (int i = selected.length - 1; i >= 0; i--) tasks.remove(selected[i]);
    }

    public static void main(String[] args) {
        // Swing components may only be used on the event dispatch thread.
        SwingUtilities.invokeLater(() -> Demo.show("Todo List", new TodoListDemo()));
    }
}
