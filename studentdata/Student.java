package studentdata;

// Student class stores student data
public class Student implements Comparable<Student> {
    private String name;
    private String address;
    private double gpa;

    public Student(String name, String address, double gpa) {
        this.name = name;
        this.address = address;
        this.gpa = gpa;
    }

    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    public double getGpa() {
        return gpa;
    }

    @Override
    public String toString() {
        return "Name: " + name + ", Address: " + address + ", GPA: " + gpa;
    }

    // Compare students by name for alphabetical sorting
    @Override
    public int compareTo(Student other) {
        return this.name.compareTo(other.name);
    }
}