
    
public class Student {
    private int id;
    private String name, email, major;
    private double gpa;

    public Student(int id, String name, String email, String major, double gpa) {
        this.id = id; this.name = name; this.email = email;
        this.major = major; this.gpa = gpa;
    }
    public int getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getMajor() { return major; }
    public double getGpa() { return gpa; }

    @Override
    public String toString() {
        return id + " | " + name + " | " + email + " | " + major + " | " + gpa;
    }
}