import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

// ============ ABSTRACTION: Abstract Class ============
// This abstract class defines common properties for all people in the system
// It cannot be instantiated directly - only through its subclasses
abstract class Person {
    // Instance variables (fields)
    protected String name;
    protected int age;

    // Constructor for Person class
    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // Abstract method - must be implemented by subclasses
    // This enforces that all Person types must have a display method
    public abstract String displayInfo();

    // Concrete method - can be used by all subclasses
    public String getBasicInfo() {
        return "Name: " + name + ", Age: " + age;
    }
}

// ============ INHERITANCE: Student extends Person ============
// Student class inherits from Person class
// It gets all properties and methods from Person
class Student extends Person {
    // Additional instance variables specific to Student
    private String studentId;
    private double gpa;
    private String major;

    // ============ CONSTRUCTOR ============
    // Constructor with all parameters
    public Student(String name, int age, String studentId, double gpa, String major) {
        // Call parent class constructor using super()
        super(name, age);
        this.studentId = studentId;
        this.gpa = gpa;
        this.major = major;
    }

    // ============ METHOD OVERLOADING (Polymorphism) ============
    // Same method name, different parameters - Compile-time polymorphism

    // Method 1: Calculate grade with just GPA
    public String calculateGrade() {
        if (gpa >= 3.7) return "A";
        else if (gpa >= 3.0) return "B";
        else if (gpa >= 2.0) return "C";
        else if (gpa >= 1.0) return "D";
        else return "F";
    }

    // Method 2: Calculate grade with GPA and bonus points (OVERLOADED)
    public String calculateGrade(double bonusPoints) {
        double adjustedGpa = gpa + bonusPoints;
        if (adjustedGpa >= 3.7) return "A";
        else if (adjustedGpa >= 3.0) return "B";
        else if (adjustedGpa >= 2.0) return "C";
        else if (adjustedGpa >= 1.0) return "D";
        else return "F";
    }

    // Method 3: Calculate grade with both bonus and penalty (OVERLOADED)
    public String calculateGrade(double bonusPoints, double penaltyPoints) {
        double adjustedGpa = gpa + bonusPoints - penaltyPoints;
        if (adjustedGpa >= 3.7) return "A";
        else if (adjustedGpa >= 3.0) return "B";
        else if (adjustedGpa >= 2.0) return "C";
        else if (adjustedGpa >= 1.0) return "D";
        else return "F";
    }

    // ============ METHOD OVERRIDING (Runtime Polymorphism) ============
    // Override the abstract method from Person class
    @Override
    public String displayInfo() {
        return String.format(
                "Student ID: %s\nName: %s\nAge: %d\nMajor: %s\nGPA: %.2f\nGrade: %s",
                studentId, name, age, major, gpa, calculateGrade()
        );
    }

    // User-defined getter methods
    public String getStudentId() { return studentId; }
    public double getGpa() { return gpa; }
    public String getMajor() { return major; }
}

// ============ INHERITANCE: Teacher extends Person ============
class Teacher extends Person {
    private String employeeId;
    private String subject;

    // Constructor
    public Teacher(String name, int age, String employeeId, String subject) {
        super(name, age);
        this.employeeId = employeeId;
        this.subject = subject;
    }

    // Override abstract method from Person
    @Override
    public String displayInfo() {
        return String.format(
                "Employee ID: %s\nName: %s\nAge: %d\nSubject: %s",
                employeeId, name, age, subject
        );
    }
}

/*

1. ABSTRACT CLASS: Person
An abstract class is a class that CANNOT be instantiated directly.
It works like a blueprint that other classes inherit from.
Fields:
- protected String name;
- protected int age;
Why protected?
• So subclasses (Student, Teacher) can access them directly.
Why is the class abstract?
• Because it contains at least one abstract method.
• Abstract classes cannot create objects directly because they are “incomplete.”
Abstract Method:
public abstract String displayInfo();
• No body here.
• Forces subclasses to implement this method.
• This is how abstraction ensures a standard structure.
Concrete Method:
public String getBasicInfo() {...}
• Shared by all children.
• Not abstract → so it has a body.
Constructor:
public Person(String name, int age)
• Abstract classes CAN have constructors.
• They are used by subclasses through super().
2. INHERITANCE: Student extends Person
Student inherits:
• name
• age
• Person constructor (via super)
• getBasicInfo()
Additional Student fields:
- studentId
- gpa
- major
Constructor:
public Student(String name, int age, String studentId, double gpa, String major)
• Initializes both inherited and new fields.
• Uses super(name, age) to call the parent constructor.
3. POLYMORPHISM (METHOD OVERLOADING)
Three calculateGrade() methods with different parameter lists:
1. calculateGrade()
2. calculateGrade(double bonusPoints)
3. calculateGrade(double bonusPoints, double penaltyPoints)
What is method overloading?
• Same method name
• Different parameters
• Happens at COMPILE TIME
• Useful for giving flexibility without changing method names.
4. POLYMORPHISM (METHOD OVERRIDING)
Student overrides the abstract method from Person:
@Override
public String displayInfo() { ... }
Why?
• To provide Student-specific formatting.
• To complete the abstract method.
• This is RUN-TIME polymorphism (decision happens at run-time).
5. Teacher Class (Also extends Person)
Teacher inherits name and age.
Fields:
- employeeId
- subject
Also overrides displayInfo() with Teacher-specific formatting.
6. MAIN GUI CLASS: StudentManagementUI extends JFrame
This class creates a Java Swing application for managing students.
Why extend JFrame?
• So the whole class becomes a window frame.
• Allows direct access to window methods like setSize(), setTitle(), etc.
Variables:
- ArrayList<Student> students → stores all student records.
- JTextField → input fields.
- JTextArea → display area for showing students.
GUI PANELS:
A. createInputPanel()
• Uses GridLayout(5,2)
• Contains labels and text fields for:
  name, age, student ID, GPA, major
B. createDisplayPanel()
• Contains a non-editable JTextArea inside a scroll pane.
C. createButtonPanel()
• Contains buttons:
  - Add Student
  - Display All Students
  - Calculate Grade with Adjustments
  - Clear
Uses ActionListeners with lambda expressions for button clicks.
7. addStudent() Method
Steps:
1. Read input from text fields.
2. Convert age (String → int) and gpa (String → double).
3. Validate empty fields.
4. Create a new Student object.
5. Add it to the ArrayList.
6. Show success message via JOptionPane.
7. Clear input fields.
Exception Handling:
• Catches NumberFormatException if user enters invalid numbers.
8. displayAllStudents() Method
What it does:
• Clears the display area.
• Checks if list is empty.
• Uses StringBuilder to efficiently build text.
• Loops through all students (enhanced for-loop).
• Calls student.displayInfo() (polymorphism).
• Displays the formatted result.
Why StringBuilder?
• Faster and more efficient than string concatenation in loops.
9. calculateGradeWithAdjustments() Method
Demonstrates method overloading in real-time.
Steps:
1. Select last added student.
2. Ask user for bonus and penalty.
3. Call all three calculateGrade() versions:
   a. no parameters
   b. with bonus
   c. with bonus + penalty
4. Display all results using JOptionPane.
Highlights compile-time polymorphism.
10. clearFields() Method
Uses setText("") to empty all input fields.
11. MAIN METHOD
public static void main(String[] args)
Uses wingUtilities.invokeLater():
• Ensures GUI runs in the Event Dispatch Thread.
• Prevents thread-related issues.
Creates the UI:
new StudentManagementUI();


*/
