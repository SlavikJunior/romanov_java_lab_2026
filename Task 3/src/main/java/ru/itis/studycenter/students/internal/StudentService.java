package ru.itis.studycenter.students.internal;

import org.springframework.stereotype.Component;
import ru.itis.studycenter.students.StudentApi;
import ru.itis.studycenter.students.StudentInfo;
import ru.itis.studycenter.students.internal.domain.Student;
import ru.itis.studycenter.students.internal.domain.StudentRepository;

@Component
public class StudentService implements StudentApi {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @Override
    public StudentInfo getStudent(String email) {
        if (email == null) {
            throw new IllegalArgumentException("Email не может быть null");
        }

        Student student = studentRepository.findByEmail(email);

        if (student == null) {
            throw new IllegalArgumentException("Студент с email " + email + " не найден");
        }

        return new StudentInfo(student.getId(), student.getFirstName(),
                student.getLastName(), student.getEmail());
    }
}
