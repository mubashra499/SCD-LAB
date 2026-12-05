\# Library Management System – Maintenance Guide



\## 1. Project Overview

This is a Java-based Library Management System developed using Maven. It manages library items, members, and book issuing and returning operations.



\## 2. Software Requirements

\- JDK 17 or later

\- Apache Maven

\- Java-compatible IDE or text editor



\## 3. Build the Project

Run this command to clean and build the project:



```bash

mvn clean install

```



\## 4. Run Tests

Execute automated tests using:



```bash

mvn test

```



\## 5. Run the Application

Run the Main class through your IDE. If a runnable JAR is configured, use:



```bash

java -jar target/your-application.jar

```



Replace the filename with the actual generated JAR filename.



\## 6. Generate API Documentation

Generate Javadoc using:



```bash

mvn javadoc:javadoc

```



Open the generated documentation:



`target/site/apidocs/index.html`



\## 7. Extending the Project

\- Create new item types by extending the `LibraryItem` class.

\- Follow existing coding conventions.

\- Add Javadoc comments to new public methods.

\- Write unit tests for new features.

\- Update documentation whenever code behavior changes.   



\## 8. Maintenance Notes

Run tests after code changes and keep comments synchronized with the actual implementation.



\## Version Control



The project uses Git for version control.

Changes should be committed with clear and meaningful commit messages.

Feature branches should be used for new updates.

