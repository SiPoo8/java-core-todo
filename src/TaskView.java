import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;

public class TaskView extends JFrame {

    // UI Components
    private JTable table;
    private JTextField title, dueDate;
    private JTextArea description;
    private JComboBox<String> status;
    private JButton add, update, delete, refresh;

    public TaskView() {
        setTitle("Java To-Do App");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 600);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // ===== TOP PANEL (Input Fields) =====
        JPanel inputPanel = new JPanel(new GridLayout(5, 2, 10, 10));
        inputPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        title = new JTextField();
        description = new JTextArea(3, 20);
        description.setLineWrap(true);
        description.setWrapStyleWord(true);
        dueDate = new JTextField();
        status = new JComboBox<>(new String[]{"Pending", "Completed"});

        inputPanel.add(new JLabel("Title:"));
        inputPanel.add(title);
        inputPanel.add(new JLabel("Description:"));
        inputPanel.add(new JScrollPane(description));
        inputPanel.add(new JLabel("Due Date (YYYY-MM-DD):"));
        inputPanel.add(dueDate);
        inputPanel.add(new JLabel("Status:"));
        inputPanel.add(status);

        // ===== BUTTON PANEL =====
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        add = new JButton("Add");
        update = new JButton("Update");
        delete = new JButton("Delete");
        refresh = new JButton("Refresh");

        buttonPanel.add(add);
        buttonPanel.add(update);
        buttonPanel.add(delete);
        buttonPanel.add(refresh);

        // Combine input + buttons
        JPanel topPanel = new JPanel();
        topPanel.setLayout(new BoxLayout(topPanel, BoxLayout.Y_AXIS));
        topPanel.add(inputPanel);
        topPanel.add(buttonPanel);

        add(topPanel, BorderLayout.NORTH);

        // ===== TABLE =====
        table = new JTable();
        table.setRowHeight(25);
        table.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);
        JScrollPane tableScrollPane = new JScrollPane(table);
        add(tableScrollPane, BorderLayout.CENTER);

        // ===== LOAD TASKS =====
        loadTasks();

        // ===== POPULATE INPUT FIELDS WHEN ROW SELECTED =====
        table.getSelectionModel().addListSelectionListener(e -> {
            int selectedRow = table.getSelectedRow();
            if (selectedRow >= 0) {
                title.setText(table.getValueAt(selectedRow, 1).toString());
                description.setText(table.getValueAt(selectedRow, 2).toString());
                dueDate.setText(table.getValueAt(selectedRow, 3).toString());
                status.setSelectedItem(table.getValueAt(selectedRow, 4).toString());
            }
        });

        // ===== ADD BUTTON =====
        add.addActionListener(e -> {
            String taskTitle = title.getText().trim();
            String taskDescription = description.getText().trim();
            String taskDueDate = dueDate.getText().trim();
            String taskStatus = (String) status.getSelectedItem();

            if (taskTitle.isEmpty() || taskDueDate.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Title and Due Date cannot be empty",
                        "Input Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            LocalDate due;
            try {
                due = LocalDate.parse(taskDueDate);
            } catch (DateTimeParseException ex) {
                JOptionPane.showMessageDialog(this, "Invalid date format. Use YYYY-MM-DD",
                        "Input Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            Task task = new Task(taskTitle, taskDescription, due, taskStatus);
            TaskDAO taskDAO = new TaskDAO();
            boolean success = taskDAO.addTask(task);

            if (success) {
                JOptionPane.showMessageDialog(this, "Task added successfully!",
                        "Success", JOptionPane.INFORMATION_MESSAGE);
                clearInputs();
                loadTasks();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to add task. Try again.",
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        // ===== UPDATE BUTTON =====
        update.addActionListener(e -> {
            int selectedRow = table.getSelectedRow();
            if (selectedRow < 0) {
                JOptionPane.showMessageDialog(this, "Please select a task to update.",
                        "No Selection", JOptionPane.WARNING_MESSAGE);
                return;
            }

            int taskId = (int) table.getValueAt(selectedRow, 0);
            String taskTitle = title.getText().trim();
            String taskDescription = description.getText().trim();
            String taskDueDate = dueDate.getText().trim();
            String taskStatus = (String) status.getSelectedItem();

            if (taskTitle.isEmpty() || taskDueDate.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Title and Due Date cannot be empty",
                        "Input Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            LocalDate due;
            try {
                due = LocalDate.parse(taskDueDate);
            } catch (DateTimeParseException ex) {
                JOptionPane.showMessageDialog(this, "Invalid date format. Use YYYY-MM-DD",
                        "Input Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            Task task = new Task(taskId, taskTitle, taskDescription, due, taskStatus);
            TaskDAO taskDAO = new TaskDAO();
            boolean success = taskDAO.updateTask(task);

            if (success) {
                JOptionPane.showMessageDialog(this, "Task updated successfully!",
                        "Success", JOptionPane.INFORMATION_MESSAGE);
                clearInputs();
                loadTasks();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to update task.",
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        // ===== DELETE BUTTON =====
        delete.addActionListener(e -> {
            int selectedRow = table.getSelectedRow();
            if (selectedRow < 0) {
                JOptionPane.showMessageDialog(this, "Please select a task to delete.",
                        "No Selection", JOptionPane.WARNING_MESSAGE);
                return;
            }

            int taskId = (int) table.getValueAt(selectedRow, 0);

            int confirm = JOptionPane.showConfirmDialog(this,
                    "Are you sure you want to delete this task?", "Confirm Delete",
                    JOptionPane.YES_NO_OPTION);

            if (confirm == JOptionPane.YES_OPTION) {
                TaskDAO taskDAO = new TaskDAO();
                boolean success = taskDAO.deleteTask(taskId);

                if (success) {
                    JOptionPane.showMessageDialog(this, "Task deleted successfully!",
                            "Success", JOptionPane.INFORMATION_MESSAGE);
                    clearInputs();
                    loadTasks();
                } else {
                    JOptionPane.showMessageDialog(this, "Failed to delete task.",
                            "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        // ===== REFRESH BUTTON =====
        refresh.addActionListener(e -> loadTasks());

        setVisible(true);
    }

    // ===== LOAD TASKS FROM DATABASE =====
    public void loadTasks() {
        String[] columnNames = {"ID", "Title", "Description", "Due Date", "Status"};
        DefaultTableModel model = new DefaultTableModel(columnNames, 0);

        TaskDAO taskDAO = new TaskDAO();
        List<Task> tasks = taskDAO.getAllTasks();

        for (Task task : tasks) {
            Object[] row = {
                    task.getId(),
                    task.getTitle(),
                    task.getDescription(),
                    task.getDueDate(),
                    task.getStatus()
            };
            model.addRow(row);
        }

        table.setModel(model);
    }

    // ===== CLEAR INPUT FIELDS =====
    private void clearInputs() {
        title.setText("");
        description.setText("");
        dueDate.setText("");
        status.setSelectedIndex(0);
    }
}
