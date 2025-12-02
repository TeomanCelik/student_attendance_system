package ybs316.project;

public class Student extends Person {

    public Student(long id, String firstName, String lastName) {
        super(id, firstName, lastName);
    }

    @Override
    public String toString() {
        return getFirstName() + " " + getLastName() + " (ID: " + getId() + ")";
    }
}
