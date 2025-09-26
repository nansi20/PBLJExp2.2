import java.io.*;
import java.util.*;

// --------- Student Class for Serialization ----------
class Student implements Serializable {
    private static final long serialVersionUID = 1L;
    int studentID;
    String name;
    String grade;

    public Student(int studentID, String name, String grade) {
        this.studentID = studentID;
        this.name = name;
        this.grade = grade;
    }

    @Override
    public String toString() {
        return "StudentID: " + studentID + ", Name: " + name + ", Grade: " + grade;
    }
}

// --------- Employee Class for File Handling ----------
class Employee implements Serializable {
    private static final long serialVersionUID = 1L;
    int id;
    String name;
    String designation;
    double salary;

    public Employee(int id, String name, String designation, double salary) {
        this.id = id;
        this.name = name;
        this.designation = designation;
        this.salary = salary;
    }

    @Override
    public String toString() {
        return "ID: " + id + ", Name: " + name + ", Designation: " + designation + ", Salary: " + salary;
    }
}

public class Main {

    static Scanner sc = new Scanner(System.in);
    static String employeeFile = "employees.dat"; // file to store employees

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("\n======= MAIN MENU =======");
            System.out.println("1. Sum of Integers (Autoboxing/Unboxing)");
            System.out.println("2. Serialization & Deserialization (Student)");
            System.out.println("3. Employee Management System (File Handling)");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = safeIntInput();

            switch (choice) {
                case 1:
                    sumOfIntegers();
                    break;
                case 2:
                    studentSerialization();
                    break;
                case 3:
                    employeeManagementSystem();
                    break;
                case 4:
                    System.out.println("Exiting... Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        } while (choice != 4);
    }

    // -------- PART A: Autoboxing and Unboxing --------
    public static void sumOfIntegers() {
        System.out.println("\n--- Sum of Integers using Autoboxing & Unboxing ---");
        System.out.println("Enter integers separated by spaces: ");
        String line = sc.nextLine();
        if (line.trim().isEmpty()) line = sc.nextLine(); // handle leftover newline

        String[] parts = line.trim().split("\\s+");
        ArrayList<Integer> numbers = new ArrayList<>();

        for (String s : parts) {
            try {
                Integer num = Integer.parseInt(s); // Autoboxing happens here
                numbers.add(num);
            } catch (NumberFormatException e) {
                System.out.println("Skipping invalid input: " + s);
            }
        }

        int sum = 0;
        for (Integer n : numbers) {
            sum += n; // Unboxing happens here
        }

        System.out.println("Numbers: " + numbers);
        System.out.println("Sum = " + sum);
    }

    // -------- PART B: Serialization & Deserialization --------
    public static void studentSerialization() {
        System.out.println("\n--- Student Serialization & Deserialization ---");
        System.out.print("Enter Student ID: ");
        int id = safeIntInput();
        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Student Grade: ");
        String grade = sc.nextLine();

        Student st = new Student(id, name, grade);

        // Serialize
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("student.ser"))) {
            oos.writeObject(st);
            System.out.println("Student object serialized to 'student.ser'");
        } catch (IOException e) {
            System.out.println("Error serializing student: " + e.getMessage());
        }

        // Deserialize
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("student.ser"))) {
            Student deserialized = (Student) ois.readObject();
            System.out.println("Deserialized Student: " + deserialized);
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error deserializing student: " + e.getMessage());
        }
    }

    // -------- PART C: Employee Management System --------
    public static void employeeManagementSystem() {
        int choice;
        do {
            System.out.println("\n--- Employee Management ---");
            System.out.println("1. Add Employee");
            System.out.println("2. Display All Employees");
            System.out.println("3. Back to Main Menu");
            System.out.print("Enter your choice: ");
            choice = safeIntInput();

            switch (choice) {
                case 1:
                    addEmployee();
                    break;
                case 2:
                    displayEmployees();
                    break;
                case 3:
                    System.out.println("Returning to Main Menu...");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 3);
    }

    private static void addEmployee() {
        System.out.print("Enter Employee ID: ");
        int id = safeIntInput();
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Designation: ");
        String designation = sc.nextLine();
        System.out.print("Enter Salary: ");
        double salary = safeDoubleInput();

        Employee emp = new Employee(id, name, designation, salary);

        ArrayList<Employee> employees = readEmployeeFile();
        employees.add(emp);
        writeEmployeeFile(employees);
        System.out.println("Employee added successfully!");
    }

    private static void displayEmployees() {
        ArrayList<Employee> employees = readEmployeeFile();
        if (employees.isEmpty()) {
            System.out.println("No employees found.");
        } else {
            System.out.println("\n--- Employee List ---");
            for (Employee e : employees) {
                System.out.println(e);
            }
        }
    }

    private static ArrayList<Employee> readEmployeeFile() {
        File file = new File(employeeFile);
        if (!file.exists()) return new ArrayList<>();

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            return (ArrayList<Employee>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            return new ArrayList<>();
        }
    }

    private static void writeEmployeeFile(ArrayList<Employee> employees) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(employeeFile))) {
            oos.writeObject(employees);
        } catch (IOException e) {
            System.out.println("Error saving employees: " + e.getMessage());
        }
    }

    // -------- Helper Input Methods --------
    private static int safeIntInput() {
        while (true) {
            try {
                String input = sc.nextLine();
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.print("Invalid number, try again: ");
            }
        }
    }

    private static double safeDoubleInput() {
        while (true) {
            try {
                String input = sc.nextLine();
                return Double.parseDouble(input);
            } catch (NumberFormatException e) {
                System.out.print("Invalid number, try again: ");
            }
        }
    }
}