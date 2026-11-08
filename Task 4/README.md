# Task 4 — Аннотации Spring и Optional

## Задание

* Spring + Spring JDBC (по аналогии с уроком Lesson 05).
* Аннотации, описанные в примере.
* Использование Optional.
* Одна необязательная зависимость: приложение работает и с уведомлениями,
  и без них.

## Решение

Maven-проект (Java 17, Spring 7.0.8, H2 2.4.240). Домен — учебный центр из
Task 1/2, но компоненты собирает Spring.

```
src/main/java/ru/itis/studycenter
├── api            StudyCenterApi, CourseInfo, CreateCourseInfo, StudentInfo
├── internal
│   ├── StudyCenterService                      @Service
│   ├── domain                                 Course, Student, StudyPlan,
│   │                                          CourseRepository, StudentRepository,
│   │                                          StudyPlanRepository
│   └── infrastructure
│       ├── database/jdbc                      CourseRepositoryJdbcImpl,
│       │                                      StudyPlanRepositoryJdbcImpl  @Repository
│       ├── memory/StudentRepositoryInMemory    @Repository
│       └── notification                       StudyPlanNotifier,
│                                              EmailStudyPlanNotifier @Primary,
│                                              SmsStudyPlanNotifier
├── config/ApplicationConfig                    @Configuration, @ComponentScan,
│                                               @PropertySource, @Bean
├── util/DatabaseCreator                        создание схемы из sql/schema.sql
└── app                                         Main + DemoRunner
```

### Аннотации из урока

| Аннотация | Где используется |
|---|---|
| `@Configuration`, `@ComponentScan`, `@PropertySource` | `ApplicationConfig` |
| `@Bean` | `JdbcTemplate`, `DataSource` |
| `@Service` | `StudyCenterService` |
| `@Repository` | `CourseRepositoryJdbcImpl`, `StudyPlanRepositoryJdbcImpl`, `StudentRepositoryInMemory` |
| `@Component` | нотифаеры |
| `@Autowired` | конструктор сервиса и репозитория, сеттеры необязательных уведомлений, поле `Environment` в конфиге |
| `@Autowired(required = false)` | сеттеры `setNotifier` и `setAdminNotifier` в `StudyCenterService` |
| `@Qualifier` | `@Qualifier("smsNotifier")` на сеттере `setAdminNotifier` |
| `@Primary` | `EmailStudyPlanNotifier` — выбирается при внедрении по типу |

Обязательные зависимости внедряются через конструктор. Необязательные
уведомления — через сеттеры с `@Autowired(required = false)`: если убрать
`@Component` у обеих реализаций, контекст всё равно поднимется, а сервис
просто не будет отправлять уведомления.

### Optional

* `CourseRepository.findById` → `Optional<Course>`;
* `StudentRepository.findByEmail` → `Optional<Student>`;
* `StudyPlanRepository.findByStudentEmail` → `Optional<StudyPlan>`;
* в сервисе — `orElseThrow` для обязательных данных и `orElseGet` для плана,
  который создается при первом добавлении курса.

## Запуск

```bash
mvn compile
java -cp "target/classes:$(mvn -q dependency:build-classpath -Dmdep.outputFile=/dev/stdout)" \
     ru.itis.studycenter.app.Main
```

База H2 файловая (`./study_center_db`), схема создается автоматически.

Проверка необязательности уведомлений: закомментируйте `@Component` у
`EmailStudyPlanNotifier` и `SmsStudyPlanNotifier` и запустите `Main` снова —
приложение должно работать без отправки сообщений.
