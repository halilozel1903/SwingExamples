import java.awt.Component;
import java.awt.Rectangle;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.awt.event.MouseEvent;
import java.io.File;
import javax.imageio.ImageIO;
import javax.swing.*;

/** Opens every example, uses it, checks what it shows and saves a screenshot in docs/screenshots. */
class DemoTest {
    public static void main(String[] args) {
        try {
            testEveryExample();
            System.out.println("All examples work.");
            System.exit(0);
        } catch (Throwable error) {
            // Open windows would keep the program running.
            error.printStackTrace();
            System.exit(1);
        }
    }

    private static void testEveryExample() throws Exception {
        var login = new LoginDemo();
        use("login", login, () -> {
            login.userField.setText("demo");
            login.passwordField.setText("wrong");
            login.loginButton.doClick();
            check(login.result.getText().contains("wrong"));
            login.passwordField.setText("swing");
            login.passwordField.postActionEvent();
            check(login.result.getText().equals("Welcome, demo!"));
        });

        var text = new TextAreaDemo();
        use("text-area", text, () -> {
            for (String line : new String[] {"Enter adds a line.", "This is the second one."}) {
                text.field.setText(line);
                text.field.postActionEvent();
            }
            check(text.area.getText().equals("Enter adds a line.\nThis is the second one.\n"));
        });

        use("statistics", new StatisticsDemo(), () -> {
            check(StatisticsDemo.mean() == 8.9);
            check(Math.abs(StatisticsDemo.standardDeviation() - 4.6465) < 0.0001);
            check(Math.abs(StatisticsDemo.mode() - 6.6667) < 0.0001);
        });

        var mouse = new MouseListenerDemo();
        use("mouse", mouse, () -> {
            send(mouse.area, MouseEvent.MOUSE_ENTERED);
            send(mouse.area, MouseEvent.MOUSE_MOVED);
            send(mouse.area, MouseEvent.MOUSE_PRESSED);
            check(mouse.area.getText().equals("Clicks: 1"));
            check(mouse.position.getText().equals("Position: 120, 40"));
        });

        var key = new KeyListenerDemo();
        use("key", key, () -> {
            key.field.setText("Swing");
            key.field.dispatchEvent(new KeyEvent(key.field, KeyEvent.KEY_PRESSED, 0, 0, KeyEvent.VK_G, 'g'));
            check(key.lastKey.getText().equals("Last key: G"));
        });

        var todo = new TodoListDemo();
        use("todo", todo, () -> {
            for (String task : new String[] {"Read about Swing", " ", "Write an example", "Take a break"}) {
                todo.input.setText(task);
                todo.addButton.doClick();
            }
            check(todo.tasks.size() == 3);
            todo.list.setSelectedIndices(new int[] {0, 2});
            todo.removeButton.doClick();
            check(todo.tasks.size() == 1 && todo.tasks.get(0).equals("Write an example"));
            todo.input.setText("Take a break");
            todo.addButton.doClick();
            todo.list.setSelectedIndex(0);
        });

        var form = new FormValidationDemo();
        use("form", form, () -> {
            form.nameField.setText("Halil");
            form.emailField.setText("name@example");
            form.saveButton.doClick();
            check(form.result.getText().startsWith("Enter an email address"));
            check(FormValidationDemo.isValidEmail("name@mail.example.com"));
        });

        var table = new TableSearchDemo();
        use("table", table, () -> {
            table.searchField.setText("c#");
            check(table.table.getRowCount() == 1);
            table.searchField.setText("go");
            check(table.table.getRowCount() == 2); // Go, and Java by James Gosling
        });
    }

    private static void use(String name, JPanel demo, Runnable steps) throws Exception {
        var frame = new JFrame[1];
        SwingUtilities.invokeAndWait(() -> frame[0] = Demo.show(demo.getClass().getSimpleName(), demo));
        SwingUtilities.invokeAndWait(steps);
        Thread.sleep(700);
        var bounds = new Rectangle(frame[0].getRootPane().getLocationOnScreen(), frame[0].getRootPane().getSize());
        var folder = new File("docs/screenshots");
        folder.mkdirs();
        ImageIO.write(new Robot().createScreenCapture(bounds), "png", new File(folder, name + ".png"));
        SwingUtilities.invokeAndWait(frame[0]::dispose);
    }

    private static void send(Component target, int event) {
        target.dispatchEvent(new MouseEvent(target, event, 0, 0, 120, 40, 1, false));
    }

    private static void check(boolean condition) {
        if (!condition) throw new AssertionError("Unexpected state");
    }
}
