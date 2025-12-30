package modul;
public class Student extends Person {

    private final double gpa;
    private static final double SCHOLARSHIP = 36660.0;

    public Student(String name, String surname, double gpa) {
        super(name, surname);
        this.gpa = gpa;
    }

    @Override
    public double getPaymentAmount() {
        if (gpa > 2.67) return SCHOLARSHIP;
        return 0;
    }

    @Override
    public String toString() {
        return "Student -> " + super.toString();
    }
}

