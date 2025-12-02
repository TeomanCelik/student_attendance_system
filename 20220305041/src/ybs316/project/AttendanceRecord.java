package ybs316.project;

import java.time.LocalDate;

public class AttendanceRecord implements Identifiable {

    private static long counter = 1;

    private final long id;
    private final Student student;
    private final LocalDate date;
    private final boolean present;

    public AttendanceRecord(Student student, LocalDate date, boolean present) {
        this.id = counter++;
        this.student = student;
        this.date = date;
        this.present = present;
    }

    @Override
    public long getId() {
        return id;
    }

    public Student getStudent() {
        return student;
    }

    public long getStudentId() {
        return student.getId();
    }

    public LocalDate getDate() {
        return date;
    }

    public boolean isPresent() {
        return present;
    }

    @Override
    public String toString() {
        return "AttendanceRecord{" +
                "id=" + id +
                ", student=" + student.getFullName() +
                " (ID=" + student.getId() + ")" +
                ", date=" + date +
                ", present=" + present +
                '}';
    }
}
