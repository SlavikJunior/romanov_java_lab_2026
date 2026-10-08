# Task 1 — Функционал учебного центра

## Задание

* Как студент, я хочу выбрать необходимый курс и добавить его в план обучения.

## Решение

Консольное Java-приложение без сторонних библиотек, повторяющее архитектуру
урока Lesson_01: `entities` → `repository` → `service` → `view`, `Main` только
запускает приложение.

```
src/ru/itis/studycenter
├── entities      Student, Course, StudyPlan
├── repository    интерфейсы + in-memory реализации
├── service       CourseService, StudentService, StudyPlanService,
│                 AddCourseToStudyPlanUseCase (сценарий использования)
├── view          ConsoleView
└── Main.java
```

Сценарий: студент вводит email → видит доступные курсы → вводит номер курса →
курс попадает в план обучения студента → план выводится на экран. Повторное
добавление курса и неверный номер обрабатываются сообщением об ошибке.

## Запуск

```bash
javac -d out $(find src -name "*.java")
java -cp out ru.itis.studycenter.Main
```

Тестовые студенты: `student@gmail.com`, `lev@gmail.com`, `mila@gmail.com`.
