# Task 3 — Maven, Spring и H2

## Задание

Maven-проект «каталог курсов»: курсы читаются из локальной H2, объекты
создаёт Spring.

1. `pom.xml`: `spring-context`, `spring-jdbc`, `h2`.
2. Файловая H2, настройки в `src/main/resources/application.properties`
   (`db.url=jdbc:h2:file:./courses_db`, `db.username`, `db.password`,
   `db.driver-class-name`).
3. Таблица `course` и демо-курсы в `src/main/resources/sql/schema.sql`.
4. Структура как в Lesson 05:
   - `ru.itis.course.CourseApi` — `getCourses()`, `getCourse(Long id)`;
   - `ru.itis.course.CourseInfo` — данные для внешнего слоя, не сущность;
   - `ru.itis.course.internal.CourseService` — реализация API;
   - `ru.itis.course.internal.domain` — `Course`, `CourseRepository`;
   - `ru.itis.course.internal.infrastructure.database.jdbc.CourseRepositoryJdbcImpl` —
     `JdbcTemplate` + `RowMapper`;
   - `ru.itis.studycenter.config.ApplicationConfig`, `ru.itis.studycenter.app.Main`.
5. `ApplicationConfig`: `@Configuration`, `@ComponentScan`,
   `@PropertySource("classpath:application.properties")`, `@Bean DataSource`
   (`DriverManagerDataSource`) и `@Bean JdbcTemplate`.
6. Сервис и репозиторий — `@Component`, зависимости через конструктор.
7. `Main` создаёт `AnnotationConfigApplicationContext`, достаёт `CourseApi`,
   выводит все курсы и один курс по id.

## Решение

Maven-проект (Java 17, Spring 7.0.8, Spring JDBC, H2 2.4.240).

```
src/main/java
├── ru/itis/course
│   ├── CourseApi, CourseInfo
│   └── internal
│       ├── CourseService                       @Component
│       ├── domain                              Course, CourseRepository
│       └── infrastructure/database/jdbc        CourseRepositoryJdbcImpl @Component
└── ru/itis/studycenter
    ├── app/Main.java                           печать каталога
    ├── config/ApplicationConfig                @Configuration, @Bean
    ├── util/DatabaseInitializer                H2, схема, демо-данные
    ├── students                                дополнительный модуль из Task 1/2
    └── studyplan                               дополнительный модуль из Task 1/2
src/main/resources
├── application.properties
└── sql/schema.sql                              course, student, study_plan
```

* Каталог курсов вынесен в отдельный пакет `ru.itis.course` с публичным API
  и `internal`-реализацией.
* `CourseRepositoryJdbcImpl` читает курсы через `JdbcTemplate` и `RowMapper`;
  при отсутствии id сервис бросает `IllegalArgumentException` с понятным
  сообщением, а не возвращает `null` наружу.
* H2 файловая (`./courses_db`), схема и демо-данные создаются при первом
  запуске.
* Модули `students` и `studyplan` оставлены из предыдущих заданий и также
  работают через H2, но `Main` Task 3 демонстрирует именно каталог курсов.

## Запуск

```bash
mvn compile
mvn -q exec:java -Dexec.mainClass=ru.itis.studycenter.app.Main
```

Ожидаемый вывод: список курсов из H2 и один курс по id.
