package scenario;

public class Student {
    private String studentId;
    private String name;
    private String course;

    public Student(String studentId, String name, String course) {
        this.studentId = studentId;
        this.name = name;
        this.course = course;
    }
        public String getDetails() {
    return"<html><center>ID: " + studentId + "<br>Name: " + name + "<br>Course: " + course + "</center></html>";
}
    }
