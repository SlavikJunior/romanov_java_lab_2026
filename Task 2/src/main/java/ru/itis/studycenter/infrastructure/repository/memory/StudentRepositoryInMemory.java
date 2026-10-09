package ru.itis.studycenter.infrastructure.repository.memory;

import ru.itis.studycenter.domain.model.Student;
import ru.itis.studycenter.domain.repository.StudentRepository;

import java.util.ArrayList;
import java.util.List;

public class StudentRepositoryInMemory implements StudentRepository {

    private final List<Student> students = new ArrayList<>();

    public StudentRepositoryInMemory() {
        students.add(new Student(1L, "Vyacheslav", "Romanov", "student@gmail.com"));
        students.add(new Student(2L, "Lev", "Talitskiy", "lev@gmail.com"));
        students.add(new Student(3L, "Mila", "Galitskaya", "mila@gmail.com"));
    }

    @Override
    public Student findByEmail(String email) {
        for (Student student : students) {
            if (student.getEmail().equals(email)) {
                return student;
            }
        }

        return null;
    }
}
