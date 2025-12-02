package ybs316.project;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Scanner;

public class ConsoleUI {

    private final StudentService studentService;
    private final AttendanceService attendanceService;
    private final Scanner scanner;
    private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy");

    public ConsoleUI() {
        Repository<Student> studentRepository = new InMemoryRepository<>();
        this.studentService = new StudentService(studentRepository);
        this.attendanceService = new AttendanceService();
        this.scanner = new Scanner(System.in);

        Person s = new Student(1L, "Demo", "Student");
        Person t = new Teacher(2L, "Demo", "Teacher");
        System.out.println("Polymorphism demo:");
        s.printInfo();
        t.printInfo();
        System.out.println("--------------------------");
    }

    public void run() {
        int choice;
        do {
            printMenu();
            choice = getIntInput("Choose an option: ");

            switch (choice) {
                case 1 -> addStudent();
                case 2 -> deleteStudent();
                case 3 -> listStudents();
                case 4 -> searchStudentsByName();
                case 5 -> searchStudentById();
                case 6 -> markAttendance();
                case 7 -> showAttendanceForStudent();
                case 0 -> System.out.println("Exiting... Bye!");
                default -> System.out.println("Invalid choice!");
            }

        } while (choice != 0);
    }

    private void printMenu() {
        System.out.println("\n=== STUDENT ATTENDANCE CONTROL SYSTEM ===");
        System.out.println("1 - Add Student");
        System.out.println("2 - Delete Student");
        System.out.println("3 - List All Students");
        System.out.println("4 - Search Students by Name");
        System.out.println("5 - Search Student by ID");
        System.out.println("6 - Mark Attendance for a Date");
        System.out.println("7 - Show Attendance for a Student");
        System.out.println("0 - Exit");
    }

    private void addStudent() {
        long id = readValidStudentId();

        System.out.print("Enter student first name: ");
        String firstName = scanner.nextLine().trim();

        System.out.print("Enter student last name: ");
        String lastName = scanner.nextLine().trim();

        Student student = new Student(id, firstName, lastName);
        boolean success = studentService.addStudent(student);
        if (success) {
            System.out.println("Student added successfully.");
        } else {
            System.out.println("A student with this id already exists.");
        }
    }

    private void deleteStudent() {
        while (true) {
            long id = readValidStudentId();
            Student student = studentService.getStudentById(id);

            if (student == null) {
                System.out.println("Student not found. Please try again.");
                continue;
            }

            boolean removed = studentService.deleteStudent(id);
            if (removed) {
                System.out.println("Student deleted successfully.");
            } else {
                System.out.println("Deletion failed.");
            }
            break;
        }
    }


    private void listStudents() {
        System.out.println("=== All Students ===");
        studentService.getAllStudents()
                .stream()
                .sorted((a, b) -> a.getFullName().compareToIgnoreCase(b.getFullName()))
                .forEach(System.out::println);
    }

    private void searchStudentsByName() {
        while (true) {
            System.out.print("Enter full name (first and last): ");
            String keyword = scanner.nextLine().trim();

            List<Student> results = studentService.searchByName(keyword);

            if (!results.isEmpty()) {
                System.out.println("=== Search Result ===");
                results.forEach(System.out::println);
                break;
            }

            System.out.println("Student not found. Please try again.");
        }
    }

    private void searchStudentById() {
        long id = readValidStudentId();
        Student student = studentService.getStudentById(id);
        if (student == null) {
            System.out.println("Student not found. Please try again.");
        } else {
            System.out.println("Student found:");
            System.out.println(student);
        }
    }

    private void markAttendance() {
        Student student;

        while (true) {
            long id = readValidStudentId();
            student = studentService.getStudentById(id);

            if (student != null) {
                break;
            }

            System.out.println("Student not found. Please try again.");
        }

        System.out.print("Enter date (dd.MM.yyyy): ");
        String dateStr = scanner.nextLine();
        LocalDate date = LocalDate.parse(dateStr, formatter);

        System.out.print("Is the student present? (y/n): ");
        String presentStr = scanner.nextLine().trim().toLowerCase();
        boolean present = presentStr.equals("y");

        attendanceService.markAttendance(student, date, present);
        System.out.println("Attendance saved.");
    }

    private void showAttendanceForStudent() {
        long id = readValidStudentId();
        Student student = studentService.getStudentById(id);
        if (student == null) {
            System.out.println("Student not found. Please try again.");
            return;
        }

        System.out.println("Attendance for: " + student.getFullName() +
                " (ID: " + student.getId() + ")");

        attendanceService.getAttendanceForStudent(student.getId())
                .forEach(record -> {
                    String status = record.isPresent() ? "PRESENT" : "ABSENT";
                    String dateStr = record.getDate().format(formatter);
                    System.out.println(dateStr + " - " + status);
                });
    }

    private int getIntInput(String message) {
        while (true) {
            try {
                System.out.print(message);
                String line = scanner.nextLine();
                return Integer.parseInt(line.trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number!");
            }
        }
    }

    private long readValidStudentId() {
        while (true) {
            System.out.print("Enter 11-digit student id: ");
            String input = scanner.nextLine().trim();

            if (input.length() == 11 && input.chars().allMatch(Character::isDigit)) {
                try {
                    return Long.parseLong(input);
                } catch (NumberFormatException e) {
                    System.out.println("Number is too large, please try again.");
                }
            } else {
                System.out.println("ID must be exactly 11 digits. Try again.");
            }
        }
    }
}
