public class Doctor extends Person {

    private String specialization;
    private int experienceYears;

    public Doctor(int id, String fullName, int age, String specialization, int experienceYears) {
        super(id, fullName, age);
        this.specialization = specialization;
        this.experienceYears = experienceYears;
    }

    public Doctor() {
        super();
        this.specialization = "General";
        this.experienceYears = 0;
    }

    public boolean canPerformSurgery() {
        return specialization.equalsIgnoreCase("Surgery")
                || specialization.equalsIgnoreCase("Cardiology");
    }

    @Override
    public String getRole() {
        return "Doctor";
    }

    @Override
    public String toString() {
        return "Doctor{id=" + id +
                ", name='" + fullName + '\'' +
                ", age=" + age +
                ", specialization='" + specialization + '\'' +
                ", experienceYears=" + experienceYears +
                '}';
    }
}
