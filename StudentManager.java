import java.util.ArrayList;
import java.util.List;

public class StudentManager {
    private List<Student> students;

    // Constructor
    public StudentManager() {
        students = new ArrayList<>();
    }

    // 1. Add Student
    public void addStudent(String id, String name, int grade) {
        // Check if student ID already exists
        if (findStudentById(id) != null) {
            System.out.println("Student with ID " + id + " already exists!");
            return;
        }

        Student student = new Student(id, name, grade);
        students.add(student);
        System.out.println("Student added successfully!");
    }

    // 2. View All Students
    public void viewAllStudents() {
        if (students.isEmpty()) {
            System.out.println("No students registered yet.");
            return;
        }

        System.out.println("\n=== All Students ===");
        System.out.println("Total Students: " + students.size());
        System.out.println("------------------------");
        for (Student student : students) {
            System.out.println(student);
        }
        System.out.println("========================\n");
    }

    // 3. Search Student by ID
    public Student findStudentById(String id) {
        for (Student student : students) {
            if (student.getId().equalsIgnoreCase(id)) {
                return student;
            }
        }
        return null;
    }

    // 3. Search Student by Name
    public List<Student> findStudentsByName(String name) {
        List<Student> foundStudents = new ArrayList<>();
        for (Student student : students) {
            if (student.getName().toLowerCase().contains(name.toLowerCase())) {
                foundStudents.add(student);
            }
        }
        return foundStudents;
    }

    // Search method with option
    public void searchStudent(String searchTerm, String searchType) {
        if (searchType.equalsIgnoreCase("id")) {
            Student student = findStudentById(searchTerm);
            if (student != null) {
                System.out.println("\n=== Student Found ===");
                System.out.println(student);
                System.out.println("======================\n");
            } else {
                System.out.println("Student with ID " + searchTerm + " not found.");
            }
        } else if (searchType.equalsIgnoreCase("name")) {
            List<Student> foundStudents = findStudentsByName(searchTerm);
            if (!foundStudents.isEmpty()) {
                System.out.println("\n=== Students Found ===");
                System.out.println("Found " + foundStudents.size() + " student(s):");
                System.out.println("------------------------");
                for (Student student : foundStudents) {
                    System.out.println(student);
                }
                System.out.println("========================\n");
            } else {
                System.out.println("No students found with name containing: " + searchTerm);
            }
        }
    }
}