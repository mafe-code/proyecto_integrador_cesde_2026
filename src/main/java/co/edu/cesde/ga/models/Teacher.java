package co.edu.cesde.ga.models;

public class Teacher extends Person {

    private Long teacherId;

    public Teacher(){
        super();
    }

    public Teacher(long teacherId, String code, String documentNumber, String firstName, String lastName, Boolean status) {
        super(userId, code, documentNumber, firstName, lastName, status);
        this.teacherId = teacherId;
    }

    public Long getTeacherId() {
        return teacherId;
    }

    public void setTeacherId(Long teacherId) {
        this.teacherId = teacherId;
    }

    @Override
    public String toString(){
        return "Teacher{"+

        "teacherId=" + teacherId +
                ", userId=" + getUserId() +
                ", documentNumber='" + getDocumentNumber() + '\'' +
                ", firstName='" + getFirstName() + '\'' +
                ", lastName='" + getLastName() + '\'' +
                ", status='" + getStatus() + '\'' +
                '}';

    }
}


