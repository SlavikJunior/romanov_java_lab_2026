# Task 2 — Учебный центр в архитектуре Lesson_02 + H2

## Задание

* Привести предыдущий проект в архитектуру урока Lesson_02 и провзаимодействовать
  с базой данных H2.

## Решение

Maven-проект (Java 17, H2 2.4.240), слои как в уроке Lesson_02:

```
src/main/java/ru/itis/studycenter
├── application
│   ├── facade       StudyCenterFacade        — точка входа для представления
│   └── usecase      GetStudentByEmail, GetAllCourses,
│                    GetStudyPlan, AddCourseToStudyPlan
├── domain
│   ├── model        Student, Course, StudyPlan
│   └── repository   StudentRepository, CourseRepository, StudyPlanRepository
├── infrastructure
│   └── repository
│       ├── memory   StudentRepositoryInMemory, CourseRepositoryInMemory,
│       │            StudyPlanRepositoryInMemory
│       └── db       StudyPlanRepositoryH2    — план обучения в H2
├── presentation/console  ConsoleApplication
├── config           ApplicationConfig        — ручное связывание компонентов
├── util             DatabaseInitializer      — подключение и создание схемы
└── Main.java
```

* План обучения хранится в H2 (файловая база `./study_center_db`), схема
  создается из `src/main/resources/schema.sql` при старте;
* зависимость `StudyPlanRepository` подменяется реализацией — приложение
  по-прежнему можно собрать на in-memory хранилище;
* подключение и SQL — через JDBC (`PreparedStatement`), как в уроке.

## Запуск

```bash
mvn compile
mvn exec:java -Dexec.mainClass=ru.itis.studycenter.Main
```

или

```bash
mvn -q compile dependency:build-classpath -Dmdep.outputFile=cp.txt
java -cp "target/classes:$(cat cp.txt)" ru.itis.studycenter.Main
```

Тестовые студенты: `student@gmail.com`, `lev@gmail.com`, `mila@gmail.com`.
План обучения сохраняется между запусками (H2-файл в каталоге проекта).
