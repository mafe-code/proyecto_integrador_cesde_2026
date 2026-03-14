package co.edu.cesde.ga.models;

public class Student extends Person {

    private String birthDate;
    private Long StudentId;

    public Student(){
        super();
        this.StudentId = null;
        this.birthDate = null;
    }


    public Student(long userId, String code, String documentNumber, String firstName, String birthDate ) {
        super(code, documentNumber, firstName, lastName, status);
        this.birthDate = birthDate;
    }

    public String getBirthDate() {
        return birthDate;
    }

    public Long getStudentId() {
        return StudentId;
    }

    public void setStudentId(Long studentId) {
        StudentId = studentId;
    }

    public void setBirthDate(String birthDate) {
        this.birthDate = birthDate;
    }

    @Override
    public String toString() {
        return "Student {"+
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
