package severov.entities;

public class Course {
    public String name;
    public int id;
    public float hours;

    public Course(String name, int id, float hours) {
        this.name = name;
        this.id = id;
        this.hours = hours;
    }

    public void displayCourseInfo() {
        System.out.println("severov.entities.Course: " + name + " (ID: " + id + ", Hours: " + hours + ")");
    }
}
