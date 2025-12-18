package severov.entities;

public abstract class Employee {
    public int ssNo;
    public String name;
    public String email;
    public int counter;

    public Employee() {
    }

    public Employee(int ssNo, String name, String email) {
        this.ssNo = ssNo;
        this.name = name;
        this.email = email;
        this.counter = 0;
    }

    public void setSsNo(int ssNo) {
        this.ssNo = ssNo;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getSsNo() {
        return ssNo;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }
}
