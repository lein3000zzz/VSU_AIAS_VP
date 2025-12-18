package severov.entities;

public class Lecturer extends ResearchAssociate {

    public Lecturer(int ssNo, String name, String email, String fieldOfStudy) {
        super(ssNo, name, email, fieldOfStudy);
    }

    public void teach(Course course) {
        System.out.println(name + " is teaching " + course.name);
    }
}
