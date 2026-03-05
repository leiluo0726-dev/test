# java-test-p0

A simple Java Web application built with Maven and Jakarta EE Servlet API.

## Project Structure

```
java-test-p0/
├── pom.xml                       # Maven configuration
├── README.md                     # This file
└── src/
    ├── main/
    │   ├── java/                 # Java source code
    │   │   └── com/
    │   │       └── example/
    │   │           └── javatestp0/
    │   │               └── HelloServlet.java
    │   ├── resources/            # Configuration files
    │   └── webapp/               # Web resources
    │       ├── index.html        # Home page
    │       └── WEB-INF/
    │           └── web.xml       # Web application config
    └── test/
        └── java/                 # Test code
            └── com/
                └── example/
                    └── javatestp0/
                        └── HelloServletTest.java
```

## Requirements

- JDK 11 or higher
- Maven 3.6 or higher

## Build and Run

### Compile the project
```bash
mvn compile
```

### Run tests
```bash
mvn test
```

### Package as WAR file
```bash
mvn package
```

### Run with Tomcat (requires Tomcat Maven plugin)
```bash
mvn tomcat7:run
```

Then access the application at: http://localhost:8080/

## Endpoints

- `http://localhost:8080/` - Home page (index.html)
- `http://localhost:8080/hello` - Hello Servlet (default)
- `http://localhost:8080/hello?name=YourName` - Hello Servlet with parameter

## Technologies Used

- Java 11
- Jakarta EE Servlet API 5.0
- Maven 3.x
- JUnit 5 for testing
