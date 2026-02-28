package co.edu.cesde.ga.app;
import co.edu.cesde.ga.models.Person;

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



    }


}
