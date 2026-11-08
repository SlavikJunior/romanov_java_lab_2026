package ru.itis.studycenter.internal.infrastructure.memory;

import org.springframework.stereotype.Repository;
import ru.itis.studycenter.internal.domain.Student;
import ru.itis.studycenter.internal.domain.StudentRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class StudentRepositoryInMemory implements StudentRepository {

    private final List<Student> students = new ArrayList<>();

    public StudentRepositoryInMemory() {
        students.add(new Student(1L, "Vyacheslav", "Romanov", "student@gmail.com"));
        students.add(new Student(2L, "Lev", "Talitskiy", "lev@gmail.com"));
        students.add(new Student(3L, "Mila", "Galitskaya", "mila@gmail.com"));
    }

    @Override
    public Optional<Student> findByEmail(String email) {
        return students.stream()
                .filter(student -> student.getEmail().equals(email))
                .findFirst();
    }
}
