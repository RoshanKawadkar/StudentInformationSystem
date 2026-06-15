
import java.util.Scanner;

public class StudentInformationSystem {

    static Scanner sc = new Scanner(System.in);
    static StudentManager manager = new StudentManager();

    public static void main(String[] args) {

        int choice;

        do {

            System.out.println("\n=================================");
            System.out.println(" STUDENT INFORMATION SYSTEM ");
            System.out.println("=================================");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");
            System.out.print("Enter Choice : ");

            while (!sc.hasNextInt()) {
                System.out.print("Invalid Input! Enter Number: ");
                sc.next();
            }

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    addStudent();
                    break;

                case 2:
                    manager.viewStudents();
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
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 6);

        sc.close();
    }

    // Add Student
    static void addStudent() {

        System.out.print("Enter Student ID: ");
        String id = sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        int age;
        do {
            System.out.print("Enter Age: ");
            age = sc.nextInt();

            if (age <= 0) {
                System.out.println("Age must be positive!");
            }

        } while (age <= 0);

        double grade;
        do {
            System.out.print("Enter Grade (0-100): ");
            grade = sc.nextDouble();

            if (grade < 0 || grade > 100) {
                System.out.println("Grade must be between 0 and 100!");
            }

        } while (grade < 0 || grade > 100);

        sc.nextLine();

        System.out.print("Enter Contact: ");
        String contact = sc.nextLine();

        Student student = new Student(id, name, age, grade, contact);

        manager.addStudent(student);
    }

    // Search Student
    static void searchStudent() {

        System.out.println("1. Search By ID");
        System.out.println("2. Search By Name");
        System.out.print("Enter Choice: ");

        int option = sc.nextInt();
        sc.nextLine();

        Student student = null;

        if (option == 1) {

            System.out.print("Enter Student ID: ");
            String id = sc.nextLine();

            student = manager.searchById(id);

        } else if (option == 2) {

            System.out.print("Enter Student Name: ");
            String name = sc.nextLine();

            student = manager.searchByName(name);
        }

        if (student != null) {

            System.out.println("\nStudent Found");
            System.out.printf("%-10s %-20s %-5s %-8s %-20s\n",
                    "ID", "Name", "Age", "Grade", "Contact");

            student.displayStudent();

        } else {
            System.out.println("Student Not Found!");
        }
    }

    // Update Student
    static void updateStudent() {

        System.out.print("Enter Student ID to Update: ");
        String id = sc.nextLine();

        Student student = manager.searchById(id);

        if (student == null) {
            System.out.println("Student Not Found!");
            return;
        }

        System.out.print("Enter New Name: ");
        String name = sc.nextLine();

        System.out.print("Enter New Age: ");
        int age = sc.nextInt();

        System.out.print("Enter New Grade: ");
        double grade = sc.nextDouble();

        sc.nextLine();

        System.out.print("Enter New Contact: ");
        String contact = sc.nextLine();

        if (manager.updateStudent(id, name, age, grade, contact)) {
            System.out.println("Student Updated Successfully!");
        } else {
            System.out.println("Update Failed!");
        }
    }

    // Delete Student
    static void deleteStudent() {

        System.out.print("Enter Student ID to Delete: ");
        String id = sc.nextLine();

        if (manager.deleteStudent(id)) {
            System.out.println("Student Deleted Successfully!");
        } else {
            System.out.println("Student Not Found!");
        }
    }
}
