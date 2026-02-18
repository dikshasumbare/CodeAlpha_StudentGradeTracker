import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

class Student {
    String name;
    int marks;

    Student(String name, int marks) {
        this.name = name;
        this.marks = marks;
    }
}

public class StudentGradesGUI extends JFrame {

    private JTextField totalField, nameField, marksField;
    private JTextArea outputArea;
    private ArrayList<Student> students = new ArrayList<>();
    private int totalStudents = 0;

    public StudentGradesGUI() {
        setTitle("Student Grade Management System");
        setSize(450, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // -------- Top Panel (Total Students) --------
        JPanel topPanel = new JPanel(new GridLayout(1, 3));
        topPanel.add(new JLabel("Total Students:"));

        totalField = new JTextField();
        topPanel.add(totalField);

        JButton setButton = new JButton("Set");
        topPanel.add(setButton);

        // -------- Input Panel --------
        JPanel inputPanel = new JPanel(new GridLayout(3, 2));

        inputPanel.add(new JLabel("Student Name:"));
        nameField = new JTextField();
        nameField.setEnabled(false);
        inputPanel.add(nameField);

        inputPanel.add(new JLabel("Marks:"));
        marksField = new JTextField();
        marksField.setEnabled(false);
        inputPanel.add(marksField);

        JButton addButton = new JButton("Add Student");
        JButton reportButton = new JButton("Show Report");

        addButton.setEnabled(false);
        reportButton.setEnabled(false);

        inputPanel.add(addButton);
        inputPanel.add(reportButton);

        // -------- Output Area --------
        outputArea = new JTextArea();
        outputArea.setEditable(false);

        add(topPanel, BorderLayout.NORTH);
        add(inputPanel, BorderLayout.CENTER);
        add(new JScrollPane(outputArea), BorderLayout.SOUTH);

        // -------- Button Actions --------
        setButton.addActionListener(e -> {
            totalStudents = Integer.parseInt(totalField.getText());
            outputArea.append("Total students set to: " + totalStudents + "\n");

            nameField.setEnabled(true);
            marksField.setEnabled(true);
            addButton.setEnabled(true);
            reportButton.setEnabled(true);
            totalField.setEnabled(false);
            setButton.setEnabled(false);
        });

        addButton.addActionListener(e -> {
            if (students.size() >= totalStudents) {
                JOptionPane.showMessageDialog(this,
                        "All students added!",
                        "Limit Reached",
                        JOptionPane.WARNING_MESSAGE);
                return;
            }

            String name = nameField.getText();
            int marks = Integer.parseInt(marksField.getText());

            students.add(new Student(name, marks));
            outputArea.append("Added: " + name + " - " + marks + "\n");

            nameField.setText("");
            marksField.setText("");
        });

        reportButton.addActionListener(e -> showReport());

        setVisible(true);
    }

    private void showReport() {
        if (students.isEmpty()) return;

        int total = 0;
        int highest = students.get(0).marks;
        int lowest = students.get(0).marks;

        outputArea.append("\n--- Summary Report ---\n");

        for (Student s : students) {
            outputArea.append(s.name + " : " + s.marks + "\n");
            total += s.marks;
            highest = Math.max(highest, s.marks);
            lowest = Math.min(lowest, s.marks);
        }

        double average = (double) total / students.size();

        outputArea.append("\nAverage: " + average);
        outputArea.append("\nHighest: " + highest);
        outputArea.append("\nLowest: " + lowest + "\n\n");
    }

    public static void main(String[] args) {
        new StudentGradesGUI();
    }
}
