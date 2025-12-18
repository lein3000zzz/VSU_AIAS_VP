package severov.entities;

public class ResearchAssociate extends Employee {
    public String fieldOfStudy;

    public ResearchAssociate() {
        super();
    }

    public ResearchAssociate(int ssNo, String name, String email, String fieldOfStudy) {
        this.ssNo = ssNo;
        this.name = name;
        this.email = email;
        this.fieldOfStudy = fieldOfStudy;
        this.counter = 0;
    }

    public void setFieldOfStudy(String fieldOfStudy) {
        this.fieldOfStudy = fieldOfStudy;
    }

    public String getFieldOfStudy() {
        return fieldOfStudy;
    }

    public void displayInfo() {
        System.out.println("Name: " + name + ", SSN: " + ssNo + ", Email: " + email + ", Field: " + fieldOfStudy);
    }
}
