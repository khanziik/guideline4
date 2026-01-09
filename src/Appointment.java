public class Appointment {

    private int appointmentId;
    private Patient patient;
    private Doctor doctor;
    private String date;

    public Appointment(int appointmentId, Patient patient, Doctor doctor, String date) {
        this.appointmentId = appointmentId;
        this.patient = patient;
        this.doctor = doctor;
        this.date = date;
    }

    public void reschedule(String newDate) {
        this.date = newDate;
    }

    @Override
    public String toString() {
        return "Appointment{id=" + appointmentId +
                ", patient=" + patient.getFullName() +
                ", doctor=" + doctor.getFullName() +
                ", date='" + date + '\'' +
                '}';
    }
}
