import java.util.*;

abstract class Person {
    protected String name;
    protected int age;

  
    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    
    public abstract void displayInfo();
}


interface Operations {
    void addStudent(Student s);
    void showAllStudents();
}


class Student extends Person {
    private int rollNo;
    private double marks;

    static String schoolName;
    static {
        schoolName = "Green Valley High School";
        System.out.println("Static Block: Welcome to " + schoolName);
    }

    public Student(int rollNo, String name, int age, double marks) {
        super(name, age);  
        this.rollNo = rollNo;
        this.marks = marks;
    }

    
    public int getRollNo() {
        return rollNo;
    }

    public double getMarks() {
        return marks;
    }

    public void setMarks(double marks) {
        this.marks = marks;
    }


    @Override
    public void displayInfo() {
        System.out.println("Roll No: " + rollNo + ", Name: " + name + ", Age: " + age + ", Marks: " + marks);
    }

  
    public void displayInfo(String extraNote) {
        System.out.println(extraNote + " -> " + name + " (" + marks + " Marks)");
    }
}


class StudentManager implements Operations {
    private List<Student> students = new ArrayList<>();

    @Override
    public void addStudent(Student s) {
        students.add(s);
        System.out.println("Student added successfully!");
    }

    @Override
    public void showAllStudents() {
        if (students.isEmpty()) {
            System.out.println("No students available.");
        } else {
            System.out.println("\n=== Student List ===");
            for (Student s : students) {
                s.displayInfo();
            }
        }
    }
}

public class Studentmanagementsystem {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentManager manager = new StudentManager();

        while (true) {
            System.out.println("\n--- Student Management System ---");
            System.out.println("1. Add Student");
            System.out.println("2. Show Students");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            if (choice == 1) {
                System.out.print("Enter Roll No: ");
                int roll = sc.nextInt();
                sc.nextLine(); // consume newline
                System.out.print("Enter Name: ");
                String name = sc.nextLine();
                System.out.print("Enter Age: ");
                int age = sc.nextInt();
                System.out.print("Enter Marks: ");
                double marks = sc.nextDouble();

                Student s = new Student(roll, name, age, marks);
                manager.addStudent(s);
            } 
            else if (choice == 2) {
                manager.showAllStudents();
            } 
            else if (choice == 3) {
                System.out.println("Exiting... Goodbye!");
                break;
            } 
            else {
                System.out.println("Invalid choice. Try again!");
            }
        }
        sc.close();
    }
} 