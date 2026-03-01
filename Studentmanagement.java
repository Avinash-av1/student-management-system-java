import java.io.*;
import java.util.*;

class Student implements Serializable {
    private int rollNo;
    private String name;
    private double marks;

    public Student(int rollNo, String name, double marks) {
        this.rollNo = rollNo;
        this.name = name;
        this.marks = marks;
    }

    public int getRollNo() { return rollNo; }
    public String getName() { return name; }
    public double getMarks() { return marks; }

    public void setMarks(double marks) { this.marks = marks; }

    @Override
    public String toString() {
        return rollNo + " , " + name + " , " + marks;
    }
}

public class Studentmanagement {
    private static final String FILE_NAME = "students.dat";
    private static List<Student> students = new ArrayList<>();

    public static void main(String[] args) {
        loadData();

        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n== Student Management System ===");
            System.out.println("1. Add Student details");
            System.out.println("2. View Students details");
            System.out.println("3. Update Marks of students");
            System.out.println("4. Delete Student details");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1 -> addStudent(sc);
                case 2 -> viewStudents();
                case 3 -> updateMarks(sc);
                case 4 -> deleteStudent(sc);
                case 5 -> saveData();
                default -> System.out.println("Invalid choice! plece enter the correct option");
            }
        } while (choice != 5);
    }

    private static void addStudent(Scanner sc) {
        System.out.print("Enter Roll No: ");
        int roll = sc.nextInt();
        sc.nextLine(); // consume newline
        System.out.print("Enter student Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Marks: ");
        double marks = sc.nextDouble();
        students.add(new Student(roll, name, marks));
        System.out.println("✅ Student details Added!");
    }

    private static void viewStudents() {
        System.out.println("\n-- Student List --");
        for (Student s : students)
            System.out.println(s);
    }

    private static void updateMarks(Scanner sc) {
        System.out.print("Enter Roll No to update: ");
        int roll = sc.nextInt();
        for (Student s : students) {
            if (s.getRollNo() == roll) {
                System.out.print("Enter new marks: ");
                s.setMarks(sc.nextDouble());
                System.out.println("✅ Marks Updated!");
                return;
            }
        }
        System.out.println("❌ Student not found!");
    }

    private static void deleteStudent(Scanner sc) {
        System.out.print("Enter Roll No to delete: ");
        int roll = sc.nextInt();
        students.removeIf(s -> s.getRollNo() == roll);
        System.out.println("✅ Student Deleted!");
    }

    private static void saveData() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(students);
            System.out.println("💾 Data saved successfully!");
        } catch (IOException e) {
            System.out.println("Error saving data: " + e.getMessage());
        }
    }

    private static void loadData() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            students = (List<Student>) ois.readObject();
        } catch (Exception e) {
            students = new ArrayList<>();
        }
    }
}

