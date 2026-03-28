package co.edu.cesde.ga.service.impl;

import co.edu.cesde.ga.models.Student;
import co.edu.cesde.ga.repository.StudentRepository;
import co.edu.cesde.ga.service.StudentService;

import java.util.List;

public class StudentServiceimpl implements StudentService {

    private final StudentRepository studentRepository;

    @Override
    public Student create(Student student) {
        if (isInvalidStudent(student) || studentRepository.existsByDocumentNumber(student.getDocumentNumber())) {
            return null;
        }
        return studentRepository.create(student);
    }

    @Override
    public boolean update(Student updatedStudent) {
        return false;
    }

    @Override
    public boolean delete(Long studentId) {
        return false;
    }

    @Override
    public Student findById(Long studentId) {
        return null;
    }

    @Override
    public List<Student> findAll() {
        return List.of();
    }

    private boolean isInvalidStudent(Student student) {
        return student == null
                || !isNotBlank(student.getCode())
                || !isNotBlank(student.getDocumentNumber())
                || !isNotBlank(student.getFirstName())
                || !isNotBlank(student.getLastName())
                || student.getStatus() == null
                || !isNotBlank(student.getBirthDate());
    }

    private boolean isNotBlank(String value) {
        return value != null && !value.isBlank();
    }

    public StudentServiceimpl(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }
}



