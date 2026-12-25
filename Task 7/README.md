# Task 7 — CourseAPI: Spring Data JPA и Web

## Задание

1. Сделать «курс — уроки» через Spring Data JPA.
2. Подключить Web.

## Решение

Maven-проект (Java 17, Spring 7.1.0, Spring Data JPA 4.2.0, Hibernate ORM
7.4.17, HikariCP, PostgreSQL JDBC, Jackson). Повторяет Lesson_09, но вместо
товара и картинок — курс и его уроки.

```
src/main/java/ru/itis/course
├── api            CourseApi, CourseInfo, LessonInfo,
│                  CreateCourseInfo, CreateLessonInfo
├── internal
│   ├── CourseService                          @Service, @Transactional
│   ├── domain                                 Course @Entity,
│   │                                          Lesson @Entity,
│   │                                          CourseRepository
│   └── infrastructure/web                     CourseController @RestController
├── config/ApplicationConfig                   HikariDataSource,
│                                              LocalContainerEntityManagerFactoryBean,
│                                              JpaTransactionManager
├── config/WebConfig                           @EnableWebMvc
└── app                                        WebInitializer, Main
src/main/resources
└── application.properties
```

### Spring Data JPA

* `CourseRepository` — `JpaRepository<Course, Long>`, реализации нет: CRUD
  (`findAll`, `findById`, `save`) генерирует Spring Data.
* Репозитории включаются через
  `@EnableJpaRepositories(basePackages = "ru.itis.course.internal.domain")`.
* Отношение из Task 6 сохранено: `Course` — `@OneToMany(mappedBy = "course",
  cascade = ALL, orphanRemoval = true)`, `Lesson` — `@ManyToOne` с
  `@JoinColumn(name = "course_id")`; связь выставляется в
  `Course.addLesson(...)`, поэтому уроки сохраняются каскадом.
* Методы чтения сервиса помечены `@Transactional(readOnly = true)`, чтобы
  lazy-коллекция уроков инициализировалась до возврата DTO.
* `hibernate.hbm2ddl.auto=update` создаёт таблицы `course` и `lesson` при
  старте, отдельный `schema.sql` не нужен.

### Web

* `WebConfig` включает Spring MVC (`@EnableWebMvc`) поверх `ApplicationConfig`.
* `WebInitializer` наследует `AbstractAnnotationConfigDispatcherServletInitializer`
  и заменяет `web.xml`: регистрирует `DispatcherServlet` на `/`.
* `CourseController` отдаёт JSON:
  * `GET /courses` — все курсы с уроками;
  * `POST /courses` — создать курс с уроками (`201 Created`);
  * `GET /courses/{id}` — курс по id, для несуществующего — `404 Not Found`
    (`CourseNotFoundException` с `@ResponseStatus`).
* `CreateCourseInfo` и `CreateLessonInfo` имеют конструкторы без аргументов и
  сеттеры, чтобы Jackson десериализовал JSON запроса; примеры запросов —
  в `src/main/resources/http/requests.http`.
* Ядро (`ApplicationConfig`) не зависит от сервлет-контейнера, поэтому `Main`
  запускает приложение как обычное консольное — без Tomcat.

## Подготовка базы

```bash
createdb -U postgres study_center
```

Параметры подключения — в `src/main/resources/application.properties`
(`db.url`, `db.username`, `db.password`). Пароль замените на свой.

## Запуск

Консольная демонстрация:

```bash
mvn compile
java -cp "target/classes:$(mvn -q dependency:build-classpath -Dmdep.outputFile=/dev/stdout)" \
     ru.itis.course.app.Main
```

В консоли: созданный курс с тремя уроками, список всех курсов и курс по id.

Web (нужен Tomcat 10+ с поддержкой Jakarta EE 10):

```bash
mvn package
cp target/course-api-spring-data-web-1.0-SNAPSHOT.war "$CATALINA_HOME/webapps/course.war"
"$CATALINA_HOME/bin/catalina.sh" run
```

```bash
curl http://localhost:8080/course/courses
curl http://localhost:8080/course/courses/1
```
