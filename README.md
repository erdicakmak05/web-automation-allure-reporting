# Web Automation with Allure Reporting

Selenium WebDriver test automation framework featuring Courgette-JVM parallel execution and Allure reporting integration.

## Tech Stack

- **Java 17**
- **Selenium 4.27** - Browser automation
- **Cucumber 7.20** - BDD framework
- **Courgette-JVM 6.13** - Parallel test execution at scenario level
- **Allure 2.29** - Advanced test reporting
- **JUnit** - Test runner
- **Maven** - Build management
- **Log4j2** - Logging framework
- **Docker / Selenium Grid** - Distributed execution

## Project Structure

```
├── src/
│   ├── configuration.properties    # Test configuration
│   └── test/
│       ├── java/
│       │   ├── pages/              # Page Object classes
│       │   ├── runners/            # Courgette + Allure runners
│       │   ├── stepdefinitions/    # Step definitions + Hooks
│       │   └── utilities/          # Driver, ConfigReader, ReusableMethods
│       └── resources/
│           └── features/           # Gherkin feature files
├── docker-compose.yml              # Selenium Grid setup
├── Dockerfile                      # Test runner container
└── .github/workflows/test.yml      # CI/CD pipeline
```

## Features

- **Parallel execution** with Courgette-JVM (configurable thread count)
- **3 Reporting options** - Allure, Courgette Extent, Cucumber HTML
- **Thread-safe WebDriver** with `ThreadLocal`
- **Screenshot on failure** with automatic report attachment
- **Docker support** with Selenium Grid
- **CI/CD ready** with GitHub Actions

## Prerequisites

- Java 17+
- Maven 3.8+
- Allure CLI (`npm install -g allure-commandline`)
- Docker & Docker Compose (optional)

## Running Tests

```bash
# Run tests
mvn clean test

# Run with Allure reporting
mvn clean test -Drunner=AllureRunner

# View Allure report
allure serve allure-results/

# Headless mode
mvn clean test -Dbrowser=chrome-headless

# Docker Selenium Grid
docker-compose up -d
docker-compose run test-runner
docker-compose down
```

## Reports

- **Allure Report** - `allure serve allure-results/`
- **Courgette Report** - `target/courgette-report/index.html`
- **Cucumber Report** - `build/cucumber-report/cucumber.html`
