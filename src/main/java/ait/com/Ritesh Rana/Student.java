public class Student {
    // 1. Private attributes (Encapsulation)
    private String name;
    private int rollNumber;
    private double marks;

    // 2. Default constructor
    public Student() {
        this.name = "Unknown";
        this.rollNumber = 0;
        this.marks = 0.0;
    }

    // 3. Parameterized constructor
    public Student(String name, int rollNumber, double marks) {
        this.name = name;
        this.rollNumber = rollNumber;
        this.marks = marks;
    }

    // 4. Getters and Setters
    public String getName() {
        return name;
    }
 
    public void setName(String name) {
        this.name = name;
    }

    public int getRollNumber() {
        return rollNumber;
    }

    public void setRollNumber(int rollNumber) {
        this.rollNumber = rollNumber;
    }

    public double getMarks() {
        return marks;
    }

    public void setMarks(double marks) {
        this.marks = marks;
    }

    // 5. Custom method to calculate grade
    public char calculateGrade() {
        if (marks >= 90) return 'A';
        else if (marks >= 75) return 'B';
        else if (marks >= 50) return 'C';
        else return 'F';
    }

    // 6. Method to display student information
    public void displayInfo() {
        System.out.println("Roll No: " + rollNumber + 
                           " | Name: " + name + 
                           " | Marks: " + marks + 
                           " | Grade: " + calculateGrade());
    }

    // 7. Main method to test the class
    public static void main(String[] args) {
        // Creating objects using the parameterized constructor
        Student s1 = new Student("Aarav Sharma", 101, 92.5);
        Student s2 = new Student("Priya Verma", 102, 78.0);

        // Creating an object using the default constructor and setters
        Student s3 = new Student();
        s3.setName("Rohan Das");
        s3.setRollNumber(103);
        s3.setMarks(45.0);

        // Displaying details
        s1.displayInfo();
        s2.displayInfo();
        s3.displayInfo();
    }
}
