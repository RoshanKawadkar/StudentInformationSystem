
import java.util.ArrayList;

class StudentManager {

    private ArrayList<Student> students = new ArrayList<>();

    // Add Student
    public void addStudent(Student student) {
        students.add(student);
        System.out.println("Student Added Successfully!");
    }

    // View Students
    public void viewStudents() {

        if (students.isEmpty()) {
            System.out.println("No Student Records Found!");
            return;
        }

        System.out.println("\n================ STUDENT RECORDS ================");
        System.out.printf("%-10s %-20s %-5s %-8s %-20s\n",
                "ID", "Name", "Age", "Grade", "Contact");
        System.out.println("---------------------------------------------------------------");

        for (Student student : students) {
            student.displayStudent();
        }
    }

    // Search by ID
    public Student searchById(String id) {
        for (Student student : students) {
            if (student.getStudentId().equalsIgnoreCase(id)) {
                return student;
            }
        }
        return null;
    }

    // Search by Name
    public Student searchByName(String name) {
        for (Student student : students) {
            if (student.getName().equalsIgnoreCase(name)) {
                return student;
            }
        }
        return null;
    }

    // Delete Student
    public boolean deleteStudent(String id) {
        Student student = searchById(id);

        if (student != null) {
            students.remove(student);
            return true;
        }
        return false;
    }

    // Update Student
    public boolean updateStudent(String id,
            String name,
            int age,
            double grade,
            String contact) {

        Student student = searchById(id);

        if (student != null) {
            student.setName(name);
            student.setAge(age);
            student.setGrade(grade);
            student.setContact(contact);
            return true;
        }

        return false;
    }
}
