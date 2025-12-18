package severov.entities;

public class AdministrativeEmployee extends Employee {

    public AdministrativeEmployee(int ssNo, String name, String email) {
        super(ssNo, name, email);
    }

    public void processDocument(String document) {
        System.out.println(name + " processed document: " + document);
        counter++;
    }
}
