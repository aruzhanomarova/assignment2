package modul;

public class Person implements Payable, Comparable<Person> {

    private static int NEXT_ID = 1;

    private final int id;
    private String firstName;
    private String lastName;

    public Person() {
        this.id = NEXT_ID++;
    }

    public Person(String firstName, String lastName) {
        this();
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public String getPosition() {
        return "Student";
    }

    @Override
    public double getPaymentAmount() {
        return 0;
    }

    @Override
    public String toString() {
        return id + ") " + firstName + " " + lastName;
    }

    @Override
    public int compareTo(Person p) {
        return Double.compare(getPaymentAmount(), p.getPaymentAmount());
    }
}
