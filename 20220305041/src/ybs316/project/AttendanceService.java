package ybs316.project;

import java.time.LocalDate;
import java.util.List;

public class AttendanceService {

    private Repository<AttendanceRecord> repository;

    // ✔ ConsoleUI BUNU İSTİYOR
    public AttendanceService() {
        this.repository = new InMemoryRepository<>();
    }

    // ✔ MainForm BUNU İSTİYOR
    public AttendanceService(Repository<AttendanceRecord> repository) {
        this.repository = repository;
    }

    // ✔ ConsoleUI ve MainForm bunu çağırır
    public void markAttendance(Student student, LocalDate date, boolean present) {
        AttendanceRecord record = new AttendanceRecord(student, date, present);
        repository.add(record);
    }

    // ✔ ConsoleUI ve MainForm bunu çağırır
    public List<AttendanceRecord> getAttendanceForStudent(long studentId) {
        return repository.getAll()
                .stream()
                .filter(r -> r.getStudent().getId() == studentId)
                .toList();
    }

    // Opsiyonel
    public List<AttendanceRecord> getAll() {
        return repository.getAll();
    }
}
