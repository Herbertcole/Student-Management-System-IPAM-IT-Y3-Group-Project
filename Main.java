import java.util.Scanner;

public class Main {
    private static StudentManager studentManager = new StudentManager();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("Welcome to Student Management System");
        System.out.println("=====================================");

        while (true) {
            displayMenu();
            int choice = getChoice();

            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    studentManager.viewAllStudents();
                    break;
                case 3:
                    searchStudent();
                    break;
                case 4:
                    System.out.println("Thank you for using Student Management System!");
                    System.out.println("Goodbye!");
                    scanner.close();
                    System.exit(0);
                    break;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
    }

    private static void displayMenu() {
        System.out.println("\n=== MAIN MENU ===");
        System.out.println("1. Add Student");
        System.out.println("2. View All Students");
        System.out.println("3. Search Student");
        System.out.println("4. Exit");
        System.out.print("Enter your choice (1-4): ");
    }

    private static int getChoice() {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private static void addStudent() {
        System.out.println("\n=== Add New Student ===");
        
        System.out.print("Enter Student ID: ");
        String id = scanner.nextLine();

        System.out.print("Enter Student Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Student Grade: ");
        int grade = 0;
        try {
            grade = Integer.parseInt(scanner.nextLine());
            if (grade < 0 || grade > 100) {
                System.out.println("Grade should be between 0 and 100!");
                return;
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid grade! Please enter a number.");
            return;
        }

        studentManager.addStudent(id, name, grade);
    }

    private static void searchStudent() {
        System.out.println("\n=== Search Student ===");
        System.out.println("1. Search by ID");
        System.out.println("2. Search by Name");
        System.out.print("Enter your choice (1-2): ");

        int searchChoice = 0;
        try {
            searchChoice = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Invalid choice!");
            return;
        }

        switch (searchChoice) {
            case 1:
                System.out.print("Enter Student ID to search: ");
                String id = scanner.nextLine();
                studentManager.searchStudent(id, "id");
                break;
            case 2:
                System.out.print("Enter Student Name to search: ");
                String name = scanner.nextLine();
                studentManager.searchStudent(name, "name");
                break;
            default:
                System.out.println("Invalid choice!");
        }
    }
}