import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.Random;

public class StudentsPanel extends JFrame {
    private JPanel mainPanel;
    private JTable studentTable;
    private JButton addNewButton;
    private JButton deleteButton;
    private JButton editButton;

    public StudentsPanel() {
        setTitle("Student Registration");
        setSize(800, 600);
        setContentPane(mainPanel);

        String[] columnNames = {
                "ID",
                "Name",
                "Age",
                "Email",
                "Phone"
        };


        DefaultTableModel model = new DefaultTableModel(columnNames, 0);
        studentTable.setModel(model);
        model.addRow(new Object[]{"1", "Abdallah", "23", "asdad@gmail.com", "12456789"});
        model.addRow(new Object[]{"1", "Abdallah", "23", "asdad@gmail.com", "12456789"});
        model.addRow(new Object[]{"1", "Abdallah", "23", "asdad@gmail.com", "12456789"});
        model.addRow(new Object[]{"1", "Abdallah", "23", "asdad@gmail.com", "12456789"});
        model.addRow(new Object[]{"1", "Abdallah", "23", "asdad@gmail.com", "12456789"});
        model.addRow(new Object[]{"1", "Abdallah", "23", "asdad@gmail.com", "12456789"});
        model.addRow(new Object[]{"1", "Abdallah", "23", "asdad@gmail.com", "12456789"});
        model.addRow(new Object[]{"1", "Abdallah", "23", "asdad@gmail.com", "12456789"});
        model.addRow(new Object[]{"1", "Abdallah", "23", "asdad@gmail.com", "12456789"});
        model.addRow(new Object[]{"1", "Abdallah", "23", "asdad@gmail.com", "12456789"});
        model.addRow(new Object[]{"1", "Abdallah", "23", "asdad@gmail.com", "12456789"});
        model.addRow(new Object[]{"1", "Abdallah", "23", "asdad@gmail.com", "12456789"});
        model.addRow(new Object[]{"1", "Abdallah", "23", "asdad@gmail.com", "12456789"});
        model.addRow(new Object[]{"1", "Abdallah", "23", "asdad@gmail.com", "12456789"});
        model.addRow(new Object[]{"1", "Abdallah", "23", "asdad@gmail.com", "12456789"});
        model.addRow(new Object[]{"1", "Abdallah", "23", "asdad@gmail.com", "12456789"});
        model.addRow(new Object[]{"1", "Abdallah", "23", "asdad@gmail.com", "12456789"});
        model.addRow(new Object[]{"1", "Abdallah", "23", "asdad@gmail.com", "12456789"});
        model.addRow(new Object[]{"1", "Abdallah", "23", "asdad@gmail.com", "12456789"});
        model.addRow(new Object[]{"1", "Abdallah", "23", "asdad@gmail.com", "12456789"});
        model.addRow(new Object[]{"1", "Abdallah", "23", "asdad@gmail.com", "12456789"});

        // Add a new student.
        addNewButton.addActionListener(e -> {
            Object[] studentData = showStudentForm(null);
            if (studentData != null) {
                model.addRow(studentData);
            }
        });

        // Edit the selected student.
        editButton.addActionListener(e -> {
            int selectedRow = studentTable.getSelectedRow();
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(this, "Please select a student first.");
                return;
            }

            int modelRow = studentTable.convertRowIndexToModel(selectedRow);
            Object[] currentData = new Object[model.getColumnCount()];
            for (int i = 0; i < model.getColumnCount(); i++) {
                currentData[i] = model.getValueAt(modelRow, i);
            }

            Object[] updatedData = showStudentForm(currentData);
            if (updatedData != null) {
                for (int i = 0; i < updatedData.length; i++) {
                    model.setValueAt(updatedData[i], modelRow, i);
                }
            }
        });

        // Delete the selected student.
        deleteButton.addActionListener(e -> {
            int selectedRow = studentTable.getSelectedRow();
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(this, "Please select a student first.");
                return;
            }

            int modelRow = studentTable.convertRowIndexToModel(selectedRow);
            model.removeRow(modelRow);
        });

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private Object[] showStudentForm(Object[] studentData) {
        String[] labels = {"ID", "Name", "Age", "Email", "Phone"};
        javax.swing.JTextField[] fields = new javax.swing.JTextField[labels.length];
        JPanel formPanel = new JPanel(new java.awt.GridLayout(labels.length, 2, 8, 8));

        for (int i = 0; i < labels.length; i++) {
            formPanel.add(new JLabel(labels[i]));
            fields[i] = new JTextField(studentData == null ? "" : String.valueOf(studentData[i]));
            formPanel.add(fields[i]);
        }

        int result = JOptionPane.showConfirmDialog(
                this,
                formPanel,
                studentData == null ? "Add New Student" : "Edit Student",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE
        );

        if (result != JOptionPane.OK_OPTION) {
            return null;
        }

        Object[] newStudentData = new Object[fields.length];
        for (int i = 0; i < fields.length; i++) {
            newStudentData[i] = fields[i].getText().trim();
        }

        return newStudentData;
    }
}
