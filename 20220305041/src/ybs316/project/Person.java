package ybs316.project;

public class Person implements Identifiable {

    protected long id;
    protected String firstName;
    protected String lastName;

    public Person(long id, String firstName, String lastName) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
    }

    @Override
    public long getId() {
        return id;
    }

    // ✔ Student'ın çağırdığı metod
    public String getFirstName() {
        return firstName;
    }

    // ✔ Student'ın çağırdığı metod
    public String getLastName() {
        return lastName;
    }

    public String getFullName() {
        return firstName + " " + lastName;
    }

    public void printInfo() {
        System.out.println("Person -> id: " + id + ", name: " + getFullName());
    }
}
