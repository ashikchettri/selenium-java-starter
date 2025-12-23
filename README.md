# Selenium Java Test Framework

A professional test automation framework built with Java, Selenium, RestAssured, TestNG, and Gradle. Supports both API and UI testing with multi-environment configuration, comprehensive logging, and CI/CD integration.

## Project Structure

```
├── build.gradle                          # Gradle build configuration
├── src/
│   ├── main/
│   │   ├── java/com/api/framework/
│   │   │   ├── client/ApiClient.java     # REST API client wrapper
│   │   │   ├── config/ConfigManager.java # Environment configuration
│   │   │   └── models/                   # POJO models (User, Post)
│   │   └── resources/
│   │       ├── config/                   # Environment configs (dev, staging, prod)
│   │       └── logback.xml               # Logging configuration
│   └── test/
│       ├── java/
│       │   ├── com/api/tests/            # API Tests
│       │   │   ├── base/BaseTest.java
│       │   │   ├── users/UserApiTest.java
│       │   │   └── posts/PostApiTest.java
│       │   └── com/ui/tests/             # UI Tests
│       │       ├── base/BaseUITest.java
│       │       ├── pages/                # Page Objects
│       │       │   ├── HomePage.java
│       │       │   └── LoginPage.java
│       │       ├── home/HomePageTest.java
│       │       └── login/LoginTest.java
│       └── resources/
│           ├── testng.xml                # All tests suite
│           ├── testng-api.xml            # API tests only
│           └── testng-ui.xml             # UI tests only
```

## Prerequisites

- Java 17+
- Gradle 8.x (wrapper included)
- Chrome or Firefox browser (for UI tests)

## Running Tests

### Run All Tests
```bash
./gradlew test
```

### Run Only API Tests
```bash
./gradlew testApi
```

### Run Only UI Tests
```bash
./gradlew testUi
```

### Run UI Tests in Headless Mode
```bash
./gradlew testUi -Pheadless=true
```

### Run UI Tests with Firefox
```bash
./gradlew testUi -Pbrowser=firefox
```

### Run UI Tests in Headless Mode with Firefox
```bash
./gradlew testUi -Pbrowser=firefox -Pheadless=true
```

### Environment-Specific Tests
```bash
# Run against dev environment
./gradlew test -Penv=dev

# Run against staging
./gradlew test -Penv=staging

# Run against production
./gradlew test -Penv=prod

# Or use shorthand tasks
./gradlew testDev
./gradlew testStaging
./gradlew testProd
```

## UI Tests

The UI tests run against [The Internet](https://the-internet.herokuapp.com), a sample website for Selenium testing.

### Test Coverage

| Test Class | Description |
|------------|-------------|
| `HomePageTest` | Verifies home page loads, available examples, navigation |
| `LoginTest` | Tests login functionality with valid/invalid credentials, logout |

### Browser Configuration

| Property | Values | Default |
|----------|--------|---------|
| `browser` | `chrome`, `firefox` | `chrome` |
| `headless` | `true`, `false` | `false` |

### Page Object Pattern

The UI tests follow the Page Object pattern for maintainability:

```java
public class LoginTest extends BaseUITest {
    private LoginPage loginPage;

    @BeforeMethod
    public void navigateToLoginPage() {
        navigateTo("/login");
        loginPage = new LoginPage(driver);
    }

    @Test
    public void testSuccessfulLogin() {
        loginPage.login("tomsmith", "SuperSecretPassword!");
        assertThat(loginPage.getFlashMessage())
            .contains("You logged into a secure area!");
    }
}
```

## API Tests

The API tests run against [JSONPlaceholder](https://jsonplaceholder.typicode.com).

### Test Coverage

| Test Class | Description |
|------------|-------------|
| `UserApiTest` | GET, POST, PUT, DELETE operations on `/users` |
| `PostApiTest` | GET, POST, PATCH operations on `/posts` with filtering |

## Configuration

### Environment Configs

Located in `src/main/resources/config/`:

| Property | Description |
|----------|-------------|
| `base.url` | API base URL |
| `api.timeout` | Request timeout in ms |
| `api.key` | API key (if required) |
| `retry.count` | Number of retry attempts |
| `retry.delay` | Delay between retries in ms |

## Logging

Logs are written to:
- **Console**: Colored output for readability
- **logs/api-tests.log**: All test logs
- **logs/api-requests.log**: HTTP request/response details

## Test Reports

After running tests, reports are available at:
- `build/reports/tests/test/index.html` - HTML report
- `build/reports/tests/test/emailable-report.html` - Emailable report

## CI/CD

This project includes GitHub Actions workflow for automated testing. See `.github/workflows/test.yml`.

The pipeline:
- Runs on push to `main` and pull requests
- Executes both API and UI tests
- Runs UI tests in headless mode
- Uploads test reports as artifacts

## Tech Stack

- **Selenium WebDriver** - Browser automation
- **WebDriverManager** - Automatic driver management
- **RestAssured** - API testing
- **TestNG** - Test framework
- **AssertJ** - Fluent assertions
- **Logback** - Logging
- **Jackson** - JSON serialization
- **Gradle** - Build tool
