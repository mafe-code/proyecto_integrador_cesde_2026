package co.edu.cesde.ga.models;

public class Student extends Person {

    private String birthDate;
    private Long StudentId;

    public Student() {
        super();
        this.StudentId = null;
        this.birthDate = null;
    }

    public Student(Long studentId, String code, String documentNumber, String firstName, String lastName, Boolean status, String birthDate) {
        super(0L, code, documentNumber, firstName, lastName, status);
        this.StudentId = studentId;
        this.birthDate = birthDate;
    }

    public String getBirthDate() { return birthDate; }
    public Long getStudentId() { return StudentId; }
    public void setStudentId(Long studentId) { StudentId = studentId; }
    public void setBirthDate(String birthDate) { this.birthDate = birthDate; }

    @Override
    public String toString() {
        return "Student {" +
                "studentId=" + StudentId +
                ", userId=" + getUserId() +
                ", documentNumber='" + getDocumentNumber() + '\'' +
                ", firstName='" + getFirstName() + '\'' +
                ", lastName='" + getLastName() + '\'' +
                ", birthDate='" + birthDate + '\'' +
                ", status='" + getStatus() + '\'' +
                '}';
    }
}