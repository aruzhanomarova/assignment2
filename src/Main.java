import modul.Employee;
import modul.Person;
import modul.Student;

void main() {

    ArrayList<Person> list = new ArrayList<>();

    list.add(new Employee("Mark", "Evans", "Manager", 42000.5));
    list.add(new Employee("Lisa", "Brown", "Developer", 51000));

    list.add(new Student("Tim", "Clark", 2.4));
    list.add(new Student("Anna", "Stone", 3.7));

    Collections.sort(list);

    printData(list);
}

public static void printData(Iterable<Person> persons) {
    for (Person p : persons) {
        System.out.printf(
                "%s earns %.2f tenge%n",
                p.toString(),
                p.getPaymentAmount()
        );
    }
}

