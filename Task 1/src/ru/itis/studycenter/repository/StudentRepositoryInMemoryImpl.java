package ru.itis.studycenter.repository;

import ru.itis.studycenter.entities.Student;

import java.util.ArrayList;
import java.util.List;

public class StudentRepositoryInMemoryImpl implements StudentRepository {

    private final List<Student> students = new ArrayList<>();

    public StudentRepositoryInMemoryImpl() {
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
