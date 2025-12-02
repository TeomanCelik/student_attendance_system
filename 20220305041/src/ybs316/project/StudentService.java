package ybs316.project;

import java.util.Comparator;
import java.util.List;

public class StudentService {

    private final Repository<Student> repository;

    public StudentService(Repository<Student> repository) {
        this.repository = repository;
    }

    public boolean addStudent(Student student) {
        return repository.add(student);
    }

    public boolean deleteStudent(long id) {
        return repository.delete(id);
    }

    public Student getStudentById(long id) {
        return repository.getById(id);
    }

    public List<Student> getAllStudents() {
        return repository.getAll();
    }

    public List<Student> searchByName(String name) {
        String keyword = name.toLowerCase().trim();
        return repository.getAll()
                .stream()
                .filter(s -> s.getFullName().toLowerCase().contains(keyword))
                .toList();
    }

    public List<Student> getAllStudentsSortedByName() {
        return repository.getAll()
                .stream()
                .sorted(Comparator.comparing(Student::getFullName, String::compareToIgnoreCase))
                .toList();
    }
}
