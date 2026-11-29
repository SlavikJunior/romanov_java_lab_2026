# Task 6 — CourseAPI: курс и уроки (JPA/Hibernate)

## Задание

1. Повторить пример (Lesson_08), но со связью «курс — уроки».
2. CourseAPI:
   * курс (аналог `Product`);
   * урок (аналог `Image`).

## Решение

Maven-проект (Java 17, Hibernate ORM 7.4.17, Spring ORM 7.0.8, HikariCP,
PostgreSQL JDBC) — повторяет Lesson_08, но вместо продукта и картинок —
курс и его уроки.

```
src/main/java/ru/itis/course
├── api            CourseApi, CourseInfo, LessonInfo,
│                  CreateCourseInfo, CreateLessonInfo
├── internal
│   ├── CourseService                          @Service
│   ├── domain                                 Course @Entity,
│   │                                          Lesson @Entity,
│   │                                          CourseRepository
│   └── infrastructure/database/jpa            CourseRepositoryJpaImpl @Repository
├── config/ApplicationConfig                   HikariDataSource,
│                                              LocalContainerEntityManagerFactoryBean,
│                                              JpaTransactionManager
└── app/Main.java
src/main/resources
└── application.properties
```

Отношение:

* `Course` — `@OneToMany(mappedBy = "course", cascade = ALL, orphanRemoval = true)`
  к `Lesson`, коллекция `LinkedHashSet` + `@OrderBy("id")`, чтобы уроки
  выводились в порядке добавления;
* `Lesson` — `@ManyToOne` с `@JoinColumn(name = "course_id")`;
* связь двусторонняя и выставляется в `Course.addLesson(...)`, поэтому
  `course_id` гарантированно попадает в таблицу `lesson`;
* список курсов читается JPQL с `left join fetch`, чтобы уроки загружались
  одним запросом;
* курс по id читается через `entityManager.find`, а lazy-коллекция уроков
  инициализируется внутри `@Transactional(readOnly = true)` — без
  `LazyInitializationException`;
* сохранение — `@Transactional` + `entityManager.persist` с каскадом на уроки.
* `hibernate.show_sql=true` и `format_sql=true`, поэтому SQL виден в консоли.

## Подготовка базы

```bash
createdb -U postgres study_center
```

Отдельный `schema.sql` не нужен: `hibernate.hbm2ddl.auto=update` создаёт и
обновляет таблицы `course` и `lesson` при старте приложения.

## Запуск

```bash
mvn compile
java -cp "target/classes:$(mvn -q dependency:build-classpath -Dmdep.outputFile=/dev/stdout)" \
     ru.itis.course.app.Main
```

В консоли: созданный курс с тремя уроками, список всех курсов и курс по id.
