package ru.itis.studycenter.application.usecase;

import ru.itis.studycenter.domain.model.Student;
import ru.itis.studycenter.domain.repository.StudentRepository;

public class GetStudentByEmailUseCase {

    private final StudentRepository studentRepository;

    public GetStudentByEmailUseCase(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public Student execute(String email) {
        if (email == null) {
            throw new RuntimeException("Email не может быть null");
        }

        Student student = studentRepository.findByEmail(email);

        if (student == null) {
            throw new RuntimeException("Студент с email " + email + " не найден");
        }

        return student;
    }
}
