import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

// ============ MAIN APPLICATION CLASS WITH GUI ============
public class StudentManagementUI extends JFrame {
    // Instance variables for UI components
    private ArrayList<Student> students;
    private JTextArea displayArea;
    private JTextField nameField, ageField, idField, gpaField, majorField;
    private JTextField bonusField, penaltyField;

    // ============ CONSTRUCTOR ============
    // Constructor initializes the GUI and data structures
    public StudentManagementUI() {
        // Initialize student list
        students = new ArrayList<>();

        // Set up the main frame
        setTitle("Student Management System - OOP Demo");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // Create and add components
        add(createInputPanel(), BorderLayout.NORTH);
        add(createDisplayPanel(), BorderLayout.CENTER);
        add(createButtonPanel(), BorderLayout.SOUTH);

        // Make frame visible
        setVisible(true);
    }

    // ============ USER-DEFINED METHOD ============
    // Creates the input panel for entering student data
    private JPanel createInputPanel() {
        JPanel panel = new JPanel(new GridLayout(5, 2, 5, 5));
        panel.setBorder(BorderFactory.createTitledBorder("Add Student Information"));

        // Create input fields with labels
        panel.add(new JLabel("Name:"));
        nameField = new JTextField();
        panel.add(nameField);

        panel.add(new JLabel("Age:"));
        ageField = new JTextField();
        panel.add(ageField);

        panel.add(new JLabel("Student ID:"));
        idField = new JTextField();
        panel.add(idField);

        panel.add(new JLabel("GPA (0.0-4.0):"));
        gpaField = new JTextField();
        panel.add(gpaField);

        panel.add(new JLabel("Major:"));
        majorField = new JTextField();
        panel.add(majorField);

        return panel;
    }

    // ============ USER-DEFINED METHOD ============
    // Creates the display area for showing student information
    private JPanel createDisplayPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Student Records"));

        // Text area with scroll pane
        displayArea = new JTextArea();
        displayArea.setEditable(false);
        displayArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane scrollPane = new JScrollPane(displayArea);

        panel.add(scrollPane, BorderLayout.CENTER);
        return panel;
    }

    // ============ USER-DEFINED METHOD ============
    // Creates the button panel with action buttons
    private JPanel createButtonPanel() {
        JPanel panel = new JPanel(new FlowLayout());

        // Add Student Button - uses built-in ActionListener
        JButton addButton = new JButton("Add Student");
        addButton.addActionListener(e -> addStudent()); // Lambda expression
        panel.add(addButton);

        // Display All Button
        JButton displayButton = new JButton("Display All Students");
        displayButton.addActionListener(e -> displayAllStudents());
        panel.add(displayButton);

        // Calculate Grade Button (demonstrates method overloading)
        JButton gradeButton = new JButton("Calculate Grade with Bonus/Penalty");
        gradeButton.addActionListener(e -> calculateGradeWithAdjustments());
        panel.add(gradeButton);

        // Clear Button - uses built-in methods
        JButton clearButton = new JButton("Clear");
        clearButton.addActionListener(e -> clearFields());
        panel.add(clearButton);

        return panel;
    }

    // ============ USER-DEFINED METHOD ============
    // Adds a new student to the system (demonstrates constructor usage)
    private void addStudent() {
        try {
            // Get input from text fields using built-in getText() method
            String name = nameField.getText().trim();
            int age = Integer.parseInt(ageField.getText().trim()); // Built-in parseInt()
            String id = idField.getText().trim();
            double gpa = Double.parseDouble(gpaField.getText().trim()); // Built-in parseDouble()
            String major = majorField.getText().trim();

            // Validation using built-in isEmpty() method
            if (name.isEmpty() || id.isEmpty() || major.isEmpty()) {
                // Built-in JOptionPane.showMessageDialog()
                JOptionPane.showMessageDialog(this, "Please fill all fields!");
                return;
            }

            // Create new Student object using constructor
            Student student = new Student(name, age, id, gpa, major);

            // Add to ArrayList using built-in add() method
            students.add(student);

            // Show success message
            JOptionPane.showMessageDialog(this,
                    "Student added successfully!\nGrade: " + student.calculateGrade());

            // Clear fields after adding
            clearFields();

        } catch (NumberFormatException ex) {
            // Exception handling with built-in getMessage()
            JOptionPane.showMessageDialog(this,
                    "Invalid input! Please enter valid numbers for age and GPA.");
        }
    }

    // ============ USER-DEFINED METHOD ============
    // Displays all students in the system
    private void displayAllStudents() {
        // Clear display area using built-in setText()
        displayArea.setText("");

        // Check if list is empty using built-in isEmpty()
        if (students.isEmpty()) {
            displayArea.setText("No students in the system.");
            return;
        }

        // Build display string using built-in StringBuilder
        StringBuilder display = new StringBuilder();
        display.append("===== ALL STUDENTS =====\n\n");

        // Loop through students using enhanced for loop
        for (Student student : students) {
            // Call overridden displayInfo() method
            display.append(student.displayInfo());
            display.append("\n" + "=".repeat(40) + "\n\n"); // Built-in repeat()
        }

        // Set text using built-in setText()
        displayArea.setText(display.toString());
    }

    // ============ USER-DEFINED METHOD (Demonstrates Method Overloading) ============
    // Shows how the same method name can be called with different parameters
    private void calculateGradeWithAdjustments() {
        if (students.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No students in the system!");
            return;
        }

        // Get the last added student
        Student student = students.get(students.size() - 1); // Built-in get() and size()

        // Show dialog with bonus and penalty inputs
        bonusField = new JTextField(5);
        penaltyField = new JTextField(5);

        JPanel inputPanel = new JPanel(new GridLayout(2, 2));
        inputPanel.add(new JLabel("Bonus Points:"));
        inputPanel.add(bonusField);
        inputPanel.add(new JLabel("Penalty Points:"));
        inputPanel.add(penaltyField);

        int result = JOptionPane.showConfirmDialog(this, inputPanel,
                "Enter Adjustments for " + student.name, JOptionPane.OK_CANCEL_OPTION);

        if (result == JOptionPane.OK_OPTION) {
            try {
                double bonus = Double.parseDouble(bonusField.getText().trim());
                double penalty = Double.parseDouble(penaltyField.getText().trim());

                // ============ DEMONSTRATING METHOD OVERLOADING ============
                // Calling the same method name with different parameters
                String grade1 = student.calculateGrade(); // No parameters
                String grade2 = student.calculateGrade(bonus); // One parameter
                String grade3 = student.calculateGrade(bonus, penalty); // Two parameters

                // Display results showing polymorphism
                String message = String.format(
                        "Student: %s\nOriginal GPA: %.2f\n\n" +
                                "DEMONSTRATING METHOD OVERLOADING:\n" +
                                "1. calculateGrade() → %s\n" +
                                "2. calculateGrade(%.2f) → %s\n" +
                                "3. calculateGrade(%.2f, %.2f) → %s",
                        student.name, student.getGpa(),
                        grade1, bonus, grade2, bonus, penalty, grade3
                );

                JOptionPane.showMessageDialog(this, message,
                        "Polymorphism Demo", JOptionPane.INFORMATION_MESSAGE);

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Invalid input!");
            }
        }
    }

    // ============ USER-DEFINED METHOD ============
    // Clears all input fields
    private void clearFields() {
        // Using built-in setText() method for each field
        nameField.setText("");
        ageField.setText("");
        idField.setText("");
        gpaField.setText("");
        majorField.setText("");
    }

    // ============ MAIN METHOD (Entry Point) ============
    public static void main(String[] args) {
        // Use SwingUtilities to ensure thread safety (built-in method)
        SwingUtilities.invokeLater(() -> {
            // Create instance of our application using constructor
            new StudentManagementUI();
        });
    }
}
