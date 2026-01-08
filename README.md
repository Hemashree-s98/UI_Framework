# UI Automation Framework with Java Playwright, Cucumber, TestNG, and Spring Boot

This is a comprehensive UI automation framework built with Gradle, featuring integration of multiple technologies for BDD testing.

## Project Structure

```
src/
├── main/java/org/example/
│   └── Main.java
├── test/
    ├── java/org/example/
    │   ├── config/
    │   │   ├── SpringBootTestConfig.java        # Spring Boot configuration
    │   │   └── CucumberSpringHooks.java         # Cucumber Spring integration
    │   ├── manager/
    │   │   └── PlaywrightManager.java           # Playwright browser management
    │   ├── pages/
    │   │   └── LoginPage.java                   # Page Object Model
    │   ├── runners/
    │   │   └── TestNGRunner.java                # TestNG runner for Cucumber
    │   ├── stepdefinitions/
    │   │   └── LoginSteps.java                  # Cucumber step definitions
    │   └── utils/
    │       └── TestUtils.java                   # Test utility methods
    └── resources/
        ├── features/
        │   └── login.feature                    # Cucumber feature file
        ├── application.properties               # Application configuration
        ├── testng.xml                          # TestNG configuration
        └── logback.xml                         # Logging configuration
```

## Technologies

- **Java 17** - Programming language
- **Gradle** - Build tool
- **Spring Boot 3.1.5** - Dependency injection framework
- **Cucumber 7.14.0** - BDD framework
- **TestNG 7.8.1** - Testing framework
- **Playwright 1.40.0** - Browser automation tool
- **Logback** - Logging framework

## Dependencies

All dependencies are managed in `build.gradle`:
- Spring Boot Starter
- Cucumber (Java, Spring, TestNG)
- TestNG
- Playwright
- JUnit 5 Platform
- SLF4J & Logback

## Setup Instructions

### Prerequisites
- Java 17 or higher
- Gradle 7.0 or higher
- Git

### Installation

1. Clone the repository:
```bash
git clone <repository-url>
cd untitled
```

2. Install Playwright browsers:
```bash
./gradlew build
```

## Configuration

### Application Properties (src/test/resources/application.properties)

```properties
base.url=http://localhost:8080           # Target application URL
playwright.headless=false               # Set to true for headless mode
playwright.browser=chromium             # Browser type: chromium, firefox, webkit
```

## Running Tests

### Run All Tests via Gradle
```bash
./gradlew test
```

### Run Tests via TestNG XML
```bash
./gradlew test -Dtestng.dtd.http=true
```

### Run Specific Test Class
```bash
./gradlew test --tests TestNGRunner
```

### Run Specific Feature File
```bash
./gradlew test --tests TestNGRunner -Dcucumber.features="src/test/resources/features/login.feature"
```

### Run in Headless Mode
```bash
./gradlew test -Dplaywright.headless=true
```

## Project Components

### 1. Spring Boot Configuration
- **SpringBootTestConfig.java**: Main configuration class with component scanning
- **CucumberSpringHooks.java**: Bridges Cucumber and Spring Boot for dependency injection

### 2. Playwright Manager
- **PlaywrightManager.java**: Manages browser lifecycle (launch, close, context creation)
- Supports Chromium, Firefox, and WebKit browsers
- Configurable headless mode

### 3. Page Object Model
- **LoginPage.java**: Encapsulates UI elements and actions for the login page
- Methods for element interaction: enterUsername(), enterPassword(), clickLoginButton()
- Validation methods: isDashboardVisible(), isErrorMessageVisible()

### 4. Step Definitions
- **LoginSteps.java**: Implements Cucumber step definitions
- Uses Spring dependency injection for PlaywrightManager and LoginPage
- Before/After hooks manage browser lifecycle per scenario

### 5. Test Utilities
- **TestUtils.java**: Common utility functions
- Screenshot capture, page title/URL retrieval, element waiting

### 6. Feature Files
- **login.feature**: BDD scenarios for user login functionality
- Multiple scenarios for valid and invalid login attempts

## Test Execution Flow

1. **Cucumber Test Discovery**: Finds all .feature files in `src/test/resources/features`
2. **Spring Context Initialization**: Loads SpringBootTestConfig with component scanning
3. **Scenario Execution**: For each scenario:
   - Before hook: Initializes Playwright browser
   - Execute step definitions: Interacts with application
   - After hook: Closes browser and cleans up resources
4. **Report Generation**: Creates HTML, JSON, and JUnit XML reports in `target/cucumber-reports/`

## Test Reports

After test execution, reports are generated in:
- **HTML Report**: `target/cucumber-reports/index.html`
- **JSON Report**: `target/cucumber-reports/cucumber.json`
- **JUnit XML Report**: `target/cucumber-reports/cucumber.xml`

View HTML report in any web browser for detailed results.

## Dependency Injection Benefits

The framework uses Spring Boot's dependency injection for:
- **Loose Coupling**: Page objects and managers are decoupled from step definitions
- **Reusability**: Same page objects can be used across multiple test classes
- **Testability**: Components can be easily mocked for unit testing
- **Configuration Management**: @Value annotation for externalized configuration

## Adding New Features

### 1. Create Feature File
```gherkin
Feature: New Feature
  Scenario: Test scenario
    Given precondition
    When action
    Then result
```

### 2. Create Page Object
```java
@Component
public class NewPage {
    private Page page;
    
    public void setPage(Page page) {
        this.page = page;
    }
    
    // Add methods for interactions
}
```

### 3. Create Step Definitions
```java
@Component
public class NewSteps {
    @Autowired
    private NewPage newPage;
    
    @Autowired
    private PlaywrightManager playwrightManager;
    
    // Add step definition methods
}
```

### 4. Update ComponentScan
Add the new component package to `SpringBootTestConfig.java` if using a different package structure.

## Best Practices

1. **Page Object Model**: Keep UI selectors and interactions in page objects
2. **Step Definition Simplicity**: Keep step definitions simple; use page objects for complex logic
3. **Configuration Externalization**: Use application.properties for environment-specific values
4. **Explicit Waits**: Use Playwright's built-in waiting mechanisms instead of Thread.sleep()
5. **Screenshot on Failure**: Capture screenshots on test failures for debugging
6. **Logging**: Use SLF4J for comprehensive logging
7. **Scenario Isolation**: Use Before/After hooks to ensure clean state between scenarios

## Troubleshooting

### Browser Not Launching
- Ensure Playwright is properly installed: `./gradlew build`
- Check browser path configuration in PlaywrightManager

### Timeout Errors
- Increase timeout values in application.properties
- Check if target application is running
- Verify selectors are correct and elements exist on page

### Spring Context Not Found
- Verify CucumberSpringHooks is in the glue path
- Check @SpringBootTest annotation configuration
- Ensure component packages are included in ComponentScan

### Report Not Generated
- Verify target directory exists
- Check plugin configuration in TestNGRunner
- Ensure test execution completed successfully

## Gradle Useful Commands

- `./gradlew build` - Build the project
- `./gradlew test` - Run all tests
- `./gradlew clean` - Clean build directory
- `./gradlew dependencies` - Show dependency tree
- `./gradlew testClasses` - Compile test classes only
- `./gradlew --info test` - Run with detailed logging

## Next Steps

1. Update `application.properties` with your target application URL
2. Modify `login.feature` with your actual test scenarios
3. Update selectors in `LoginPage.java` to match your application
4. Add more page objects and step definitions as needed
5. Run tests: `./gradlew test`

## Contact & Support

For issues, questions, or improvements, please refer to the documentation or project repository.

