import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        Person p1 = new Patient(1, "Hanna", 17, "O+");
        Person p2 = new Doctor(101, "Dr. Isa", 45, "Cardiology", 20);

        ArrayList<Person> people = new ArrayList<>();
        people.add(p1);
        people.add(p2);

        for (Person person : people) {
            System.out.println(person.getRole());

            if (person instanceof Doctor) {
                Doctor d = (Doctor) person;
                System.out.println(d.canPerformSurgery());
            }
        }

        Patient patient = (Patient) p1;
        Doctor doctor = (Doctor) p2;

        Appointment appointment =
                new Appointment(1, patient, doctor, "2025-05-20");

        System.out.println(appointment);
        appointment.reschedule("2025-06-01");
        System.out.println(appointment);
    }
}
