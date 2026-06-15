import java.util.Scanner;
import java.util.ArrayList;

class Student {
    private String name;
    private int age;
    private double grade;
    private String studentId;
    private String contact;

    public Student(String name, int age, double grade, String studentId, String contact) {
        this.name = name;
        this.age = age;
        this.grade = grade;
        this.studentId = studentId;
        this.contact = contact;
    }

    // Getters
    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public double getGrade() {
        return grade;
    }

    public String getStudentId() {
        return studentId;
    }

    public String getContact() {
        return contact;
    }

    // Setters
    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        if (age > 0) {
            this.age = age;
        } else {
            System.out.println("Age must be positive!");
        }
    }

    public void setGrade(double grade) {
        if (grade >= 0 && grade <= 100) {
            this.grade = grade;
        } else {
            System.out.println("Grade must be between 0 and 100!");
        }
    }

    public void setContact(String contact) {
        this.contact = contact;
    }

    public void displayInfo() {
        System.out.println("------------------------------");
        System.out.println("Student ID : " + studentId);
        System.out.println("Name       : " + name);
        System.out.println("Age        : " + age);
        System.out.println("Grade      : " + grade);
        System.out.println("Contact    : " + contact);
        System.out.println("------------------------------");
    }
}

public class Main {

    private static ArrayList<Student> students = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        boolean running = true;

        while (running) {

            System.out.println("\n=== STUDENT INFORMATION SYSTEM ===");
            System.out.println("1. Add New Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:
                    addStudent();
                    break;

                case 2:
                    viewAllStudents();
                    break;

                case 3:
                    searchStudent();
                    break;

                case 4:
                    updateStudent();
                    break;

                case 5:
                    deleteStudent();
                    break;

                case 6:
                    running = false;
                    System.out.println("Thank you for using Student Information System!");
                    break;

                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }

        scanner.close();
    }

    private static void addStudent() {

        System.out.println("\n=== ADD NEW STUDENT ===");

        System.out.print("Enter Student ID: ");
        String studentId = scanner.nextLine();

        System.out.print("Enter Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Age: ");
        int age = scanner.nextInt();

        System.out.print("Enter Grade: ");
        double grade = scanner.nextDouble();
        scanner.nextLine();

        System.out.print("Enter Contact: ");
        String contact = scanner.nextLine();

        Student student = new Student(name, age, grade, studentId, contact);
        students.add(student);

        System.out.println("Student added successfully!");
    }

    private static void viewAllStudents() {

        System.out.println("\n=== ALL STUDENTS ===");

        if (students.isEmpty()) {
            System.out.println("No students found!");
            return;
        }

        System.out.printf("%-12s %-20s %-6s %-8s %-20s%n",
                "ID", "Name", "Age", "Grade", "Contact");

        System.out.println("----------------------------------------------------------------");

        for (Student student : students) {
            System.out.printf("%-12s %-20s %-6d %-8.2f %-20s%n",
                    student.getStudentId(),
                    student.getName(),
                    student.getAge(),
                    student.getGrade(),
                    student.getContact());
        }
    }

    private static void searchStudent() {

        System.out.println("\n=== SEARCH STUDENT ===");
        System.out.print("Enter Student ID: ");

        String id = scanner.nextLine();

        for (Student student : students) {

            if (student.getStudentId().equalsIgnoreCase(id)) {
                System.out.println("Student Found:");
                student.displayInfo();
                return;
            }
        }

        System.out.println("Student not found!");
    }

    private static void updateStudent() {

        System.out.println("\n=== UPDATE STUDENT ===");
        System.out.print("Enter Student ID: ");

        String id = scanner.nextLine();

        for (Student student : students) {

            if (student.getStudentId().equalsIgnoreCase(id)) {

                System.out.print("Enter New Name: ");
                student.setName(scanner.nextLine());

                System.out.print("Enter New Age: ");
                student.setAge(scanner.nextInt());

                System.out.print("Enter New Grade: ");
                student.setGrade(scanner.nextDouble());
                scanner.nextLine();

                System.out.print("Enter New Contact: ");
                student.setContact(scanner.nextLine());

                System.out.println("Student updated successfully!");
                return;
            }
        }

        System.out.println("Student not found!");
    }

    private static void deleteStudent() {

        System.out.println("\n=== DELETE STUDENT ===");
        System.out.print("Enter Student ID: ");

        String id = scanner.nextLine();

        for (Student student : students) {

            if (student.getStudentId().equalsIgnoreCase(id)) {
                students.remove(student);
                System.out.println("Student deleted successfully!");
                return;
            }
        }

        System.out.println("Student not found!");
    }
}