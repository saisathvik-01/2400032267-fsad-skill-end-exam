# FSAD End Exam Hibernate Project

This Maven project demonstrates Hibernate persistence for a `Supplier` entity in package `com.klef.fsad.exam`.

## Project structure

- `pom.xml` - Maven configuration
- `src/main/resources/hibernate.cfg.xml` - Hibernate configuration
- `src/main/java/com/klef/fsad/exam/Supplier.java` - Entity class
- `src/main/java/com/klef/fsad/exam/ClientDemo.java` - Client class that inserts and updates records
- `src/main/java/com/klef/fsad/exam/HibernateUtil.java` - Hibernate utility for `SessionFactory`

## Database

- Uses H2 embedded database
- Database name: `fsadendexam`
- Stored as a local file `fsadendexam.mv.db`

## Run

Use Maven to compile and execute:

```bash
mvn compile exec:java -Dexec.mainClass=com.klef.fsad.exam.ClientDemo
```

Or with the configured exec plugin:

```bash
mvn exec:java
```
