# romanov_java_lab_2026

Домашние задания по курсу Java / Spring (2026). Каждое задание — отдельная
папка `Task N` в корне репозитория.

## Требования

* JDK 17+ (проверено на JDK 21),
* Maven 3.9+,
* PostgreSQL для `Task 5`–`Task 7` (база `study_center`).

## Задания

| Папка | Тема |
|---|---|
| `Task 1` | Слоистая архитектура: entities, repository, service, view |
| `Task 2` | Чистая архитектура и хранение плана в H2 |
| `Task 3` | Maven, Spring, H2: каталог курсов |
| `Task 4` | Аннотации Spring и Optional |
| `Task 5` | PostgreSQL, HikariCP, JdbcTemplate |
| `Task 6` | Hibernate: курс и уроки |
| `Task 7` | Spring Data JPA и Web: курс и уроки |

В каждой папке есть свой `README.md` с описанием решения и командами запуска.
В каждом проекте есть `.gitignore`; общие правила также продублированы в
корневом `.gitignore`.

## Быстрый запуск

```bash
cd "Task 2" && mvn compile && mvn -q exec:java -Dexec.mainClass=ru.itis.studycenter.Main
cd "Task 3" && mvn compile && mvn -q exec:java -Dexec.mainClass=ru.itis.studycenter.app.Main
cd "Task 4" && mvn compile && mvn -q exec:java -Dexec.mainClass=ru.itis.studycenter.app.Main
cd "Task 5" && mvn compile && mvn -q exec:java -Dexec.mainClass=ru.itis.course.app.Main
cd "Task 6" && mvn compile && mvn -q exec:java -Dexec.mainClass=ru.itis.course.app.Main
cd "Task 7" && mvn compile && mvn -q exec:java -Dexec.mainClass=ru.itis.course.app.Main
```

`Task 1` собирается без Maven:

```bash
cd "Task 1"
find src -name '*.java' -print0 | xargs -0 javac -d out
java -cp out ru.itis.studycenter.Main
```

Для `Task 5`–`Task 7` предварительно создайте базу и примените схему
(`Task 5`) либо дайте Hibernate создать таблицы (`Task 6` и `Task 7`). В `Task 7`
web-часть дополнительно разворачивается как `war` в Tomcat.

```bash
createdb -U postgres study_center
psql -U postgres -d study_center -f "Task 5/src/main/resources/sql/schema.sql"
```

Параметры подключения задаются в `src/main/resources/application.properties`
каждого проекта. Тестовые пользователи учебного центра в `Task 1`–`Task 4`:
`student@gmail.com`, `lev@gmail.com`, `mila@gmail.com`.
