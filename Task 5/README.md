# Task 5 — CourseAPI: JdbcTemplate + HikariCP + PostgreSQL

## Задание

* Создать проект, в котором будет: JdbcTemplate, HikariCP, PostgreSQL.
* CourseAPI:
  * создать курс;
  * получить все курсы;
  * получить отдельный курс по его id.
* В папке resources создать `sql/schema.sql` с `create table` для таблицы курсов.
* В `Main` создать два курса и вывести все курсы и один курс по id.

## Решение

Maven-проект (Java 17, Spring 7.0.8, HikariCP 7.1.0, PostgreSQL JDBC 42.7.14).

```
src/main/java/ru/itis/course
├── api            CourseApi, CourseInfo, CreateCourseInfo
├── internal
│   ├── CourseService                             @Service
│   ├── domain                                  Course, CourseRepository
│   └── infrastructure/database/jdbc            CourseRepositoryJdbcImpl @Repository
├── config/ApplicationConfig                     HikariDataSource + JdbcTemplate
└── app/Main.java                                create 2 → get all → get by id
src/main/resources
├── application.properties
└── sql/schema.sql
```

* Данные — в PostgreSQL, доступ через `JdbcTemplate` (`query`, `queryForObject`,
  `update` с `GeneratedKeyHolder`);
* `DataSource` — `HikariDataSource` с пулом из `db.hikari.max-pool-size`;
* `CourseRepository.findById` возвращает `Optional`, сервис бросает
  `IllegalArgumentException`, если курс не найден;
* `createCourse` возвращает созданный курс вместе со сгенерированным id.

## Подготовка базы

```bash
createdb -U postgres study_center
psql -U postgres -d study_center -f src/main/resources/sql/schema.sql
```

Параметры подключения — в `src/main/resources/application.properties`
(`db.url`, `db.username`, `db.password`).

## Запуск

```bash
mvn compile
java -cp "target/classes:$(mvn -q dependency:build-classpath -Dmdep.outputFile=/dev/stdout)" \
     ru.itis.course.app.Main
```
