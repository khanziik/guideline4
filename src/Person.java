public abstract class Person {

    protected int id;
    protected String fullName;
    protected int age;

    public Person(int id, String fullName, int age) {
        this.id = id;
        this.fullName = fullName;
        this.age = age;
    }

    public Person() {
        this.id = 0;
        this.fullName = "Unknown";
        this.age = 0;
    }

    public abstract String getRole();

    public int getId() {
        return id;
    }

    public String getFullName() {
        return fullName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age >= 0) {
            this.age = age;
        }
    }
}
