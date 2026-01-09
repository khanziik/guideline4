public class Patient extends Person {

    private String bloodType;

    public Patient(int id, String fullName, int age, String bloodType) {
        super(id, fullName, age);
        this.bloodType = bloodType;
    }

    public Patient() {
        super();
        this.bloodType = "Unknown";
    }

    public String getBloodType() {
        return bloodType;
    }

    public void setBloodType(String bloodType) {
        this.bloodType = bloodType;
    }

    public boolean isMinor() {
        return age < 18;
    }

    @Override
    public String getRole() {
        return "Patient";
    }

    @Override
    public String toString() {
        return "Patient{id=" + id +
                ", name='" + fullName + '\'' +
                ", age=" + age +
                ", bloodType='" + bloodType + '\'' +
                '}';
    }
}
