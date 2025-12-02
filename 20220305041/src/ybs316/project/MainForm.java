package ybs316.project;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;

public class MainForm extends JFrame {

    private final StudentService studentService;
    private final AttendanceService attendanceService;
    private final DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd.MM.yyyy");

    private JTextField txtAddId;
    private JTextField txtAddFirstName;
    private JTextField txtAddLastName;
    private JTextArea txtAreaStudents;

    private JTextField txtAttId;
    private JTextField txtAttDate;
    private JComboBox<String> cmbAttStatus;
    private JTextArea txtAreaAttendance;

    private JTextField txtSearchId;
    private JTextField txtSearchName;
    private JTextArea txtAreaSearch;

    public MainForm() {
        Repository<Student> studentRepository = new InMemoryRepository<>();
        Repository<AttendanceRecord> attendanceRepository = new InMemoryRepository<>();

        seedInitialStudents(studentRepository);

        this.studentService = new StudentService(studentRepository);
        this.attendanceService = new AttendanceService(attendanceRepository);

        initUI();
    }

    private void seedInitialStudents(Repository<Student> repo) {
        repo.add(new Student(20220305041L, "Teoman", "Çelik"));
        repo.add(new Student(20220305042L, "Ayşe", "Yılmaz"));
        repo.add(new Student(20220305043L, "Mehmet", "Demir"));
        repo.add(new Student(20220305044L, "Zeynep", "Arslan"));
        repo.add(new Student(20220305045L, "Selin", "Aydın"));
        repo.add(new Student(20220305046L, "Ahmet", "Kaya"));
        repo.add(new Student(20220305047L, "Ece", "Yıldız"));
        repo.add(new Student(20220305048L, "Can", "Yurt"));
        repo.add(new Student(20220305049L, "Deniz", "Aksoy"));
        repo.add(new Student(20220305050L, "Mert", "Özkan"));
    }

    private void initUI() {
        setTitle("Student Attendance System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 600);
        setLocationRelativeTo(null);

        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("Students", createStudentPanel());
        tabs.addTab("Attendance", createAttendancePanel());
        tabs.addTab("Search", createSearchPanel());

        add(tabs, BorderLayout.CENTER);
        setVisible(true);
    }

    private JPanel createStudentPanel() {
        JPanel panel = new JPanel(new BorderLayout());

        JPanel inputPanel = new JPanel(new GridLayout(5, 2, 5, 5));
        inputPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        txtAddId = new JTextField();
        txtAddFirstName = new JTextField();
        txtAddLastName = new JTextField();

        JButton btnAddStudent = new JButton("Add Student");
        JButton btnListStudents = new JButton("List All Students");
        JButton btnDeleteStudent = new JButton("Delete Student");

        inputPanel.add(new JLabel("Student ID (11 digits):"));
        inputPanel.add(txtAddId);
        inputPanel.add(new JLabel("First Name:"));
        inputPanel.add(txtAddFirstName);
        inputPanel.add(new JLabel("Last Name:"));
        inputPanel.add(txtAddLastName);
        inputPanel.add(btnAddStudent);
        inputPanel.add(btnListStudents);
        inputPanel.add(new JLabel());
        inputPanel.add(btnDeleteStudent);

        txtAreaStudents = new JTextArea();
        txtAreaStudents.setEditable(false);
        txtAreaStudents.setFont(new Font("SansSerif", Font.PLAIN, 16));
        JScrollPane scroll = new JScrollPane(txtAreaStudents);

        panel.add(inputPanel, BorderLayout.NORTH);
        panel.add(scroll, BorderLayout.CENTER);

        btnAddStudent.addActionListener(e -> onAddStudent());
        btnListStudents.addActionListener(e -> onListStudents());
        btnDeleteStudent.addActionListener(e -> onDeleteStudent());

        return panel;
    }

    private JPanel createAttendancePanel() {
        JPanel panel = new JPanel(new BorderLayout());

        JPanel inputPanel = new JPanel(new GridLayout(4, 2, 5, 5));
        inputPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        txtAttId = new JTextField();
        txtAttDate = new JTextField();
        cmbAttStatus = new JComboBox<>(new String[]{"Present", "Absent"});

        JButton btnMarkAttendance = new JButton("Save Attendance");
        JButton btnShowAttendance = new JButton("Show Attendance For Student");

        inputPanel.add(new JLabel("Student ID (11 digits):"));
        inputPanel.add(txtAttId);
        inputPanel.add(new JLabel("Date (dd.MM.yyyy):"));
        inputPanel.add(txtAttDate);
        inputPanel.add(new JLabel("Status:"));
        inputPanel.add(cmbAttStatus);
        inputPanel.add(btnMarkAttendance);
        inputPanel.add(btnShowAttendance);

        txtAreaAttendance = new JTextArea();
        txtAreaAttendance.setEditable(false);
        txtAreaAttendance.setFont(new Font("SansSerif", Font.PLAIN, 16));
        JScrollPane scroll = new JScrollPane(txtAreaAttendance);

        panel.add(inputPanel, BorderLayout.NORTH);
        panel.add(scroll, BorderLayout.CENTER);

        btnMarkAttendance.addActionListener(e -> onMarkAttendance());
        btnShowAttendance.addActionListener(e -> onShowAttendance());

        return panel;
    }

    private JPanel createSearchPanel() {
        JPanel panel = new JPanel(new BorderLayout());

        JPanel inputPanel = new JPanel();
        inputPanel.setLayout(new BoxLayout(inputPanel, BoxLayout.Y_AXIS));
        inputPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        txtSearchId = new JTextField();
        JButton btnSearchById = new JButton("Search by ID");

        JPanel idRow = new JPanel(new BorderLayout(5, 5));
        idRow.add(new JLabel("Student ID (11 digits):"), BorderLayout.WEST);
        idRow.add(txtSearchId, BorderLayout.CENTER);
        idRow.add(btnSearchById, BorderLayout.EAST);

        txtSearchName = new JTextField();
        JButton btnSearchByName = new JButton("Search by Name");

        JPanel nameRow = new JPanel(new BorderLayout(5, 5));
        nameRow.add(new JLabel("Full Name (or part):"), BorderLayout.WEST);
        nameRow.add(txtSearchName, BorderLayout.CENTER);
        nameRow.add(btnSearchByName, BorderLayout.EAST);

        inputPanel.add(idRow);
        inputPanel.add(Box.createVerticalStrut(8));
        inputPanel.add(nameRow);

        txtAreaSearch = new JTextArea();
        txtAreaSearch.setEditable(false);
        txtAreaSearch.setFont(new Font("SansSerif", Font.PLAIN, 16));
        JScrollPane scroll = new JScrollPane(txtAreaSearch);

        panel.add(inputPanel, BorderLayout.NORTH);
        panel.add(scroll, BorderLayout.CENTER);

        btnSearchById.addActionListener(e -> onSearchById());
        btnSearchByName.addActionListener(e -> onSearchByName());

        return panel;
    }

    private void onAddStudent() {
        Long id = parseStudentId(txtAddId.getText());
        if (id == null) return;

        String firstName = txtAddFirstName.getText().trim();
        String lastName = txtAddLastName.getText().trim();

        if (firstName.isEmpty() || lastName.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "First name and last name cannot be empty.",
                    "Validation Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        Student student = new Student(id, firstName, lastName);
        boolean added = studentService.addStudent(student);

        if (added) {
            JOptionPane.showMessageDialog(this, "Student added successfully.");
        } else {
            JOptionPane.showMessageDialog(this,
                    "A student with this ID already exists.",
                    "Add Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void onDeleteStudent() {
        Long id = parseStudentId(txtAddId.getText());
        if (id == null) return;

        boolean deleted = studentService.deleteStudent(id);
        if (deleted) {
            JOptionPane.showMessageDialog(this, "Student deleted.");
        } else {
            JOptionPane.showMessageDialog(this,
                    "Student not found.",
                    "Delete Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void onListStudents() {
        List<Student> students = studentService.getAllStudentsSortedByName();
        StringBuilder sb = new StringBuilder();
        if (students.isEmpty()) {
            sb.append("No students found.\n");
        } else {
            for (Student s : students) {
                sb.append(s.getId())
                        .append(" - ")
                        .append(s.getFullName())
                        .append("\n");
            }
        }
        txtAreaStudents.setText(sb.toString());
    }

    private void onMarkAttendance() {
        Long id = parseStudentId(txtAttId.getText());
        if (id == null) return;

        Student student = studentService.getStudentById(id);
        if (student == null) {
            JOptionPane.showMessageDialog(this,
                    "Student not found.",
                    "Not Found",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        LocalDate date = parseDate(txtAttDate.getText());
        if (date == null) return;

        boolean present = cmbAttStatus.getSelectedItem().equals("Present");
        attendanceService.markAttendance(student, date, present);
        JOptionPane.showMessageDialog(this, "Attendance saved.");
    }

    private void onShowAttendance() {
        Long id = parseStudentId(txtAttId.getText());
        if (id == null) return;

        Student student = studentService.getStudentById(id);
        if (student == null) {
            txtAreaAttendance.setText("Student not found.\n");
            return;
        }

        List<AttendanceRecord> list = attendanceService.getAttendanceForStudent(id);
        StringBuilder sb = new StringBuilder();

        sb.append("Student: ").append(student.getId())
                .append(" - ").append(student.getFullName()).append("\n");

        if (list.isEmpty()) {
            sb.append("No attendance records.\n");
        } else {
            for (AttendanceRecord r : list) {
                sb.append("Date: ")
                        .append(r.getDate().format(dateFormatter))
                        .append(" - ")
                        .append(r.isPresent() ? "Present" : "Absent")
                        .append("\n");
            }
        }
        txtAreaAttendance.setText(sb.toString());
    }

    private void onSearchById() {
        Long id = parseStudentId(txtSearchId.getText());
        if (id == null) return;

        Student student = studentService.getStudentById(id);
        if (student == null) {
            txtAreaSearch.setText("Student not found.\n");
        } else {
            txtAreaSearch.setText(student.getId() + " - " + student.getFullName());
        }
    }

    private void onSearchByName() {
        String name = txtSearchName.getText().trim();
        if (name.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Please enter a name.",
                    "Validation Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        List<Student> list = studentService.searchByName(name);
        StringBuilder sb = new StringBuilder();
        if (list.isEmpty()) {
            sb.append("No student found.\n");
        } else {
            for (Student s : list) {
                sb.append(s.getId())
                        .append(" - ")
                        .append(s.getFullName())
                        .append("\n");
            }
        }
        txtAreaSearch.setText(sb.toString());
    }

    private Long parseStudentId(String text) {
        String input = text.trim();

        if (input.length() != 11 || !input.chars().allMatch(Character::isDigit)) {
            JOptionPane.showMessageDialog(this,
                    "Student ID must be 11 digits.",
                    "Invalid ID",
                    JOptionPane.ERROR_MESSAGE);
            return null;
        }

        try {
            return Long.parseLong(input);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    "Invalid number.",
                    "Invalid ID",
                    JOptionPane.ERROR_MESSAGE);
            return null;
        }
    }

    private LocalDate parseDate(String text) {
        try {
            return LocalDate.parse(text.trim(), dateFormatter);
        } catch (DateTimeParseException e) {
            JOptionPane.showMessageDialog(this,
                    "Date must be dd.MM.yyyy",
                    "Invalid Date",
                    JOptionPane.ERROR_MESSAGE);
            return null;
        }
    }
}
