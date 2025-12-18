package severov;

import severov.entities.*;
import java.util.Date;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== University Management System Demo ===\n");

        Course javaCourse = new Course("Java Programming", 101, 45.5f);
        Course aiCourse = new Course("Artificial Intelligence", 102, 60.0f);

        System.out.println("--- Courses ---");
        javaCourse.displayCourseInfo();
        aiCourse.displayCourseInfo();
        System.out.println();

        ResearchAssociate researcher = new ResearchAssociate(12345, "Dr. Smith", "smith@university.edu", "Computer Science");
        Lecturer lecturer = new Lecturer(67890, "Prof. Johnson", "johnson@university.edu", "Machine Learning");

        System.out.println("--- Research Associates ---");
        researcher.displayInfo();
        System.out.println();

        System.out.println("--- Lecturers ---");
        lecturer.displayInfo();
        System.out.println();

        System.out.println("--- Teaching Activities ---");
        lecturer.teach(javaCourse);
        lecturer.teach(aiCourse);
        System.out.println();

        Faculty csFaculty = new Faculty();
        csFaculty.name = "Faculty of Computer Science";

        Institute institute = new Institute();
        institute.name = "Technical University";
        institute.address = "123 Campus Drive";

        System.out.println("--- Faculty ---");
        System.out.println("Faculty: " + csFaculty.name);
        System.out.println();

        System.out.println("--- Institute ---");
        System.out.println("Institute: " + institute.name);
        System.out.println("Address: " + institute.address);
        System.out.println();

        Project researchProject = new Project();
        researchProject.name = "AI Research Project";
        researchProject.start = new Date();
        researchProject.end = new Date(System.currentTimeMillis() + 365L * 24 * 60 * 60 * 1000);

        Participation participation = new Participation();
        participation.hours = 120;

        System.out.println("--- Projects ---");
        System.out.println("Project: " + researchProject.name);
        System.out.println("Start: " + researchProject.start);
        System.out.println("Participation Hours: " + participation.hours);
    }
}
