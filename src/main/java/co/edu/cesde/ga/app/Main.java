package co.edu.cesde.ga.app;
import co.edu.cesde.ga.models.Person;
import co.edu.cesde.ga.models.Student;
import co.edu.cesde.ga.models.Teacher;

public class Main {
    public static void main(String[] args) {
        System.out.println("hello world!");
        Person person = new Person();
        Person person2 = new Person();
        Person person3 = new Person();

        person.setFirstName("john");
        person.getFirstName();
        person2.setFirstName("juan");
        person2.getFirstName();
        person3.setFirstName("Erica");
        person3.getFirstName();

        Person person4 = new Person(1l,"123","1036257052","mafe","correa",true);

        System.out.println(person.toString());
        System.out.println(person2.toString());
        System.out.println(person3.toString());
        System.out.println(person4.toString());

        Student student = new Student();
        student.setFirstName("rosio");
        student.setBirthDate("2009-01-24");
        System.out.println(student.toString());


        Teacher teacher = new Teacher();
        teacher.setFirstName("sofia");
        System.out.println(teacher.toString());

        Student student2 = new Student(2L, "234", "1024356780", "vanesa");
        System.out.println(student2.toString());

        Teacher teacher2 = new Teacher(3L, "456", "45678901", "Junior", "Hernandez", true);
        System.out.println(teacher2.toString());
    }
}








