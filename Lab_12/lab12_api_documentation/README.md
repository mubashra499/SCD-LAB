# Lab 12 - Software Documentation I: User Manuals & API Documentation

Maven project `lab12_api_documentation`: Lab 11 code with complete Javadoc, a `package-info.java` for every package,
`maven-javadoc-plugin` configured in `pom.xml`, and an end-user manual.

| Task | Where |
|---|---|
| Task 1 - Javadoc with `@param`, `@return`, `@throws` | all classes in `src/main/java`; review table in `docs/Task_Walkthrough.md` |
| Task 2 - generate HTML docs | `mvn javadoc:javadoc` then open `target/site/apidocs/index.html` |
| User manual vs API docs | `USER_MANUAL.md`, `docs/Task_Walkthrough.md` |
| Post-lab Q1-Q3 | `docs/POST_LAB_ANSWERS.md` |

## Run

```
mvn javadoc:javadoc
mvn clean test package
```
