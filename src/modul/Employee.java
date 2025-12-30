package modul;

public class Employee extends Person {

    private final String jobTitle;
    private final double salary;

    public Employee(String name, String surname, String jobTitle, double salary) {
        super(name, surname);
        this.jobTitle = jobTitle;
        this.salary = salary;
    }

    public String getPosition() {
        return jobTitle;
    }

    @Override
    public double getPaymentAmount() {
        return salary;
    }

    @Override
    public String toString() {
        return "Employee -> " + super.toString();
    }
}
