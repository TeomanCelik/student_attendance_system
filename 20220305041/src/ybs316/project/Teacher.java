package ybs316.project;

public class Teacher extends Person {

    public Teacher(long id, String firstName, String lastName) {
        super(id, firstName, lastName);
    }

    public void printInfo() {
        System.out.println("Teacher -> id: " + getId() + ", name: " + getFullName());
    }

    @Override
    public String toString() {
        return "Teacher{id=" + getId() + ", name='" + getFullName() + "'}";
    }
}
