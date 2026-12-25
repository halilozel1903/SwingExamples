# Swing Examples

[![CI](https://github.com/halilozel1903/SwingExamples/actions/workflows/ci.yml/badge.svg)](https://github.com/halilozel1903/SwingExamples/actions/workflows/ci.yml)

Eight small desktop programs that show how to build a user interface and handle events with Java Swing.

| Login | Text area | Statistics |
| :---: | :---: | :---: |
| ![Login](docs/screenshots/login.png) | ![Text area](docs/screenshots/text-area.png) | ![Statistics](docs/screenshots/statistics.png) |
| **Mouse** | **Keyboard** | **To-do list** |
| ![Mouse](docs/screenshots/mouse.png) | ![Keyboard](docs/screenshots/key.png) | ![To-do list](docs/screenshots/todo.png) |
| **Form validation** | **Table search** | |
| ![Form validation](docs/screenshots/form.png) | ![Table search](docs/screenshots/table.png) | |

## Examples

| File | What it shows |
| --- | --- |
| [`LoginDemo`](src/LoginDemo.java) | A text field, a password field and a button |
| [`TextAreaDemo`](src/TextAreaDemo.java) | A text area with line wrap in a scroll pane |
| [`StatisticsDemo`](src/StatisticsDemo.java) | Mean, standard deviation, coefficient of variation and mode of grouped data |
| [`MouseListenerDemo`](src/MouseListenerDemo.java) | Mouse events with `MouseAdapter` |
| [`KeyListenerDemo`](src/KeyListenerDemo.java) | A key listener, and a key binding for a shortcut |
| [`TodoListDemo`](src/TodoListDemo.java) | A `JList` with a `DefaultListModel` |
| [`FormValidationDemo`](src/FormValidationDemo.java) | Checking a form and moving the focus to the mistake |
| [`TableSearchDemo`](src/TableSearchDemo.java) | A `JTable` that filters while you type, with `TableRowSorter` |

Each example is a `JPanel`. [`Demo`](src/Demo.java) puts it in a window.

## Run

You need JDK 17 or newer and nothing else.

```sh
javac -d out src/*.java
java -cp out TodoListDemo
```

## Test

[`DemoTest`](test/DemoTest.java) opens every example, uses it, checks the result and saves the screenshots above. CI runs it on a virtual display.

```sh
javac -d out src/*.java test/*.java
java -cp out DemoTest
```
