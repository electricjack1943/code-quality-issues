# Code Coverage Setup Guide

## ✅ Configuration Complete

Code coverage is now configured using **JaCoCo** (Java Code Coverage). The setup includes:

1. ✅ JaCoCo Maven plugin added to `pom.xml`
2. ✅ SonarQube configured to read coverage reports
3. ✅ Test directory structure created

## How It Works

1. **JaCoCo Agent**: Attaches to the JVM during test execution to collect coverage data
2. **Coverage Reports**: Generated after tests run in `target/site/jacoco/`
3. **SonarQube Integration**: Automatically reads the XML report and displays coverage in SonarQube

## Running Tests with Coverage

### Generate Coverage Report

```bash
# Run tests and generate coverage
mvn clean test

# View HTML coverage report
open target/site/jacoco/index.html
```

### Full Analysis with Coverage

```bash
# Run tests, generate coverage, and send to SonarQube
mvn clean verify sonar:sonar
```

This will:
1. Compile the code
2. Run tests (if any exist)
3. Generate JaCoCo coverage report
4. Run static analysis tools
5. Send everything (including coverage) to SonarQube

## Viewing Coverage

### Local HTML Report

After running `mvn test`, view the detailed HTML report:

```bash
open target/site/jacoco/index.html
```

The report shows:
- **Line coverage**: Which lines were executed
- **Branch coverage**: Which branches (if/else) were taken
- **Method coverage**: Which methods were called
- **Class coverage**: Which classes were used

### SonarQube Dashboard

After running `mvn sonar:sonar`, coverage metrics appear in SonarQube:
- Overall coverage percentage
- Coverage by file
- Coverage trends over time
- Uncovered lines highlighted

## Current Coverage Status

**Note**: This project currently has minimal test coverage because:
- The code has intentional design issues (circular dependencies)
- Hardcoded dependencies make unit testing difficult
- This is intentional for demonstrating code quality issues

To see meaningful coverage, you would need to:
1. Add more unit tests
2. Refactor code to be more testable (which would fix some of the quality issues!)

## Adding More Tests

To increase coverage, add test files in `src/test/java/`:

```java
package com.example.service;

import org.junit.Test;
import static org.junit.Assert.*;

public class UserServiceTest {
    @Test
    public void testSomething() {
        // Your test code
    }
}
```

## Coverage Goals

Common coverage targets:
- **80%+ line coverage**: Good coverage
- **90%+ line coverage**: Excellent coverage
- **100% coverage**: Usually not practical or necessary

## Troubleshooting

### No Coverage Data

If you see 0% coverage:
- Make sure tests are running: `mvn test`
- Check that test classes follow naming: `*Test.java` or `*Tests.java`
- Verify JaCoCo agent is attached (check Maven output)

### Coverage Not Showing in SonarQube

- Ensure you run `mvn verify` (not just `mvn test`) before `mvn sonar:sonar`
- Check that `target/site/jacoco/jacoco.xml` exists
- Verify `sonar-project.properties` has the correct path

### Tests Not Running

- Check test class naming (must end with `Test` or `Tests`)
- Verify JUnit is in dependencies (already configured)
- Check for compilation errors: `mvn clean compile test-compile`

## Coverage Exclusions

To exclude certain classes from coverage (e.g., generated code, DTOs):

Add to `pom.xml` in JaCoCo plugin configuration:

```xml
<configuration>
    <excludes>
        <exclude>**/generated/**</exclude>
        <exclude>**/dto/**</exclude>
    </excludes>
</configuration>
```

## Next Steps

1. **Run a test**: `mvn test` to see coverage report
2. **View coverage**: Open `target/site/jacoco/index.html`
3. **Send to SonarQube**: `mvn sonar:sonar` to see coverage in dashboard
4. **Add more tests**: Increase coverage by writing more test cases

