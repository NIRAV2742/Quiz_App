package models;

public class Student {
    private String name;
    private String email;
    private String password;
    private String rollNo;

    public Student(String name, String email, String password, String rollNo) {
        this.name = name;
        this.email = email;
        this.password = password;
        this.rollNo = rollNo;
    }

    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPassword() { return password; }
    public String getRollNo() { return rollNo; }

    public void setName(String name) { this.name = name; }
    public void setEmail(String email) { this.email = email; }
    public void setPassword(String password) { this.password = password; }
    public void setRollNo(String rollNo) { this.rollNo = rollNo; }
}
