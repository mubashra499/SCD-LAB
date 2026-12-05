# Lab 13 - Task 2: Maintenance Guide & Regenerated Docs

* `MAINTENANCE.md` (project root) covers how to build (`mvn clean install`), test (`mvn test`) and run
  (`java -jar target/lab13_maintenance_docs-1.0.0.jar` or the `Lab11Main` class), the package layout, the
  non-obvious design decisions, and how to extend the project.
* The `maven-jar-plugin` in `pom.xml` writes `com.hitms.lms.Lab11Main` as the JAR's main class, so `java -jar` works
  (the project has no runtime dependencies).

## Regenerate the API docs

```
mvn javadoc:javadoc
```

Open `target/site/apidocs/index.html` and confirm that:

* `LibraryDatabase.getInstancesCreated()` shows the corrected sentence (0 before the first call, never more than 1 afterwards);
* `LibraryItemFactory.createLibraryItem` shows "surrounding spaces ignored".

The JDK `javadoc` tool was run on this source with `-Xdoclint:all` and produced no warnings. You still need to run the
Maven command yourself for your screenshot.
