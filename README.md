# Code Quality Issues Demo Project

This Java project is intentionally designed with various code quality issues for educational purposes and code quality analysis. It demonstrates common anti-patterns, code smells, and security vulnerabilities that static analysis tools like SonarQube would identify.

## Project Structure

```
src/main/java/com/example/
├── controller/
│   └── UserController.java    - Poor layering, high complexity, security issues
├── service/
│   └── UserService.java       - Circular dependencies, high complexity
├── repository/
│   └── UserRepository.java    - Circular dependencies, SQL injection, resource leaks
├── model/
│   └── User.java              - Missing equals/hashCode/toString
├── util/
│   ├── SecurityUtil.java      - Weak encryption, hardcoded credentials
│   └── ValidationUtil.java    - High complexity, duplicate code
├── config/
│   └── DatabaseConfig.java    - Resource leaks, hardcoded secrets
└── Application.java           - Main entry point

```

## Code Quality Issues by Category

### 1. Excessive Cyclomatic Complexity

**Location:** Multiple classes

- **UserController.processUserRequest()** - Deeply nested if-else statements and switch cases creating complexity > 20
- **UserService.validateUser()** - Multiple nested conditions with complexity > 15
- **UserRepository.findUsers()** - Complex SQL building with many conditional branches
- **ValidationUtil.validateInput()** - Nested conditionals for different input types

**Impact:** Makes code difficult to understand, test, and maintain. Increases risk of bugs.

### 2. Circular Dependencies

**Location:** Service, Repository, and Controller classes

- **UserService** depends on **UserController**
- **UserController** depends on **UserService** (via UserRepository)
- **UserRepository** depends on **UserService**

**Circular Dependency Chain:**
```
UserController → UserService → UserController
UserService → UserRepository → UserService
UserRepository → UserService → UserController
```

**Impact:** Makes the codebase tightly coupled, difficult to test in isolation, and can cause initialization issues.

### 3. Poor Layering (Hard to Test)

**Location:** UserController, UserService

- **UserController** directly accesses database (should only handle HTTP requests)
- Business logic mixed in controller layer
- Direct instantiation of dependencies (no dependency injection)
- Static method calls and hardcoded dependencies

**Impact:** 
- Cannot mock dependencies for unit testing
- Business logic cannot be tested independently
- Violates Single Responsibility Principle
- Makes integration testing difficult

### 4. Security Issues

#### SQL Injection Vulnerabilities
- **UserController.getUserById()** - Direct string concatenation in SQL
- **UserRepository.findByEmail()** - User input directly in SQL query
- **UserRepository.findUsers()** - Multiple SQL injection points

#### Hardcoded Credentials
- **UserController** - Hardcoded database password: `password123`
- **UserRepository** - Hardcoded database password: `root123`
- **DatabaseConfig** - Default password: `changeme123`
- **SecurityUtil.isAdmin()** - Hardcoded admin credentials

#### Weak Cryptography
- **SecurityUtil.encrypt()** - Uses deprecated DES algorithm
- **SecurityUtil.hashPassword()** - Uses MD5 (cryptographically broken)
- **SecurityUtil.validatePassword()** - Very weak password requirements (only 4 characters)
- Hardcoded encryption keys throughout

#### Information Disclosure
- **SecurityUtil.logSensitiveData()** - Logs sensitive information
- **DatabaseConfig.getApiKey()** - Hardcoded API key in source code

### 5. Resource Management Issues

#### Unclosed Resources
- **UserController.getUserById()** - Connection, Statement, ResultSet never closed
- **UserController.readConfigFile()** - FileInputStream never closed
- **UserController.getAllUsers()** - Connection leak
- **UserRepository.save()** - Connection and PreparedStatement never closed
- **DatabaseConfig.getConnection()** - FileInputStream never closed
- **DatabaseConfig.loadConfiguration()** - Multiple FileInputStream leaks

**Impact:** Memory leaks, connection pool exhaustion, file handle exhaustion

### 6. Code Smells

#### Empty Catch Blocks
- Multiple locations swallow exceptions without logging or handling

#### Duplicate Code
- **UserService.isUserEligible()** and **UserService.canUserVote()** - Identical logic
- **ValidationUtil.isEligible()** - Duplicates logic from UserService

#### Missing Methods
- **User** class missing `equals()`, `hashCode()`, and `toString()`

#### Commented Code
- (Intentionally not included, but common in real projects)

#### Unused Imports/Variables
- Various unused imports throughout

#### Raw Types
- (Could be added - using `List` instead of `List<String>`)

## Running Static Analysis

This project is configured with multiple static analysis tools. All tools are configured to run automatically during the Maven build lifecycle, but you can also run them individually.

### Prerequisites

1. **Java 11+** installed
2. **Maven 3.6+** installed
3. (Optional) **SonarQube Server** for full SonarQube analysis

### Quick Start - Run All Tools

Run all static analysis tools at once:
```bash
mvn clean verify
```

This will execute:
- Checkstyle (during validate phase)
- PMD (during verify phase)
- SpotBugs (during verify phase)

Reports will be generated in `target/` directory.

### Individual Tool Execution

#### 1. SonarQube

**Option A: Using SonarCloud (Free, Cloud-based)**

1. Sign up at [sonarcloud.io](https://sonarcloud.io)
2. Create a new project and get your project key and token
3. Run analysis:
```bash
mvn clean verify sonar:sonar \
  -Dsonar.projectKey=your-project-key \
  -Dsonar.organization=your-org \
  -Dsonar.host.url=https://sonarcloud.io \
  -Dsonar.login=your-token
```

**Option B: Using Local SonarQube Server**

1. Download and start SonarQube server from [sonarqube.org](https://www.sonarqube.org/downloads/)
2. Access the web interface at `http://localhost:9000`
3. Create a project and generate a token
4. Run analysis:
```bash
mvn clean verify sonar:sonar \
  -Dsonar.host.url=http://localhost:9000 \
  -Dsonar.login=your-generated-token
```

**Option C: Using sonar-project.properties (Simplified)**

The project includes `sonar-project.properties` file. If you have SonarQube configured, simply run:
```bash
mvn sonar:sonar
```

**View Reports:**
- SonarCloud: Check your project dashboard at sonarcloud.io
- Local SonarQube: Open `http://localhost:9000` and navigate to your project

#### 2. PMD (Programming Mistake Detector)

**Run PMD analysis:**
```bash
mvn pmd:pmd
```

**View HTML report:**
```bash
open target/site/pmd.html
# Or on Linux:
xdg-open target/site/pmd.html
```

**PMD checks for:**
- Unused code
- Code size issues
- Design problems
- Import issues
- Coupling issues

**Configuration:** PMD rules are configured in `pom.xml`. The plugin uses standard PMD rulesets including:
- Quickstart rules
- Unused code detection
- Code size violations
- Design issues
- Coupling problems

#### 3. SpotBugs (Bug Finder)

**Run SpotBugs analysis:**
```bash
mvn spotbugs:check
```

**Generate HTML report:**
```bash
mvn spotbugs:gui
# Or view the XML report:
open target/spotbugsXml.xml
```

**View HTML report:**
```bash
open target/site/spotbugs.html
```

**SpotBugs detects:**
- Correctness bugs
- Bad practices
- Performance issues
- Security vulnerabilities
- Multithreaded correctness
- Dodgy code patterns

**Configuration:** See `spotbugs-include.xml` for filter configuration.

#### 4. Checkstyle (Code Style Checker)

**Run Checkstyle:**
```bash
mvn checkstyle:check
```

**Generate HTML report:**
```bash
mvn checkstyle:checkstyle
open target/site/checkstyle.html
```

**Checkstyle validates:**
- Naming conventions
- Code formatting
- Import organization
- Code structure
- Missing equals/hashCode
- Whitespace issues

**Configuration:** See `checkstyle.xml` for custom rules.

### Viewing All Reports

After running `mvn clean verify`, you can view all reports:

```bash
# PMD Report
open target/site/pmd.html

# SpotBugs Report  
open target/site/spotbugs.html

# Checkstyle Report
open target/site/checkstyle.html

# Or generate site with all reports
mvn site
open target/site/index.html
```

### Integration with CI/CD

All tools are configured to **not fail the build** (`failOnError: false`), making them suitable for CI/CD pipelines where you want to collect metrics without blocking deployments.

To make builds fail on violations, update `pom.xml`:
- PMD: Set `<failOnViolation>true</failOnViolation>`
- SpotBugs: Set `<failOnError>true</failOnError>`
- Checkstyle: Set `<failsOnError>true</failsOnError>`

### Recommended Analysis Workflow

1. **First Run:** Execute all tools to get baseline
   ```bash
   mvn clean verify
   ```

2. **Review Reports:** Check HTML reports in `target/site/`

3. **SonarQube Analysis:** For comprehensive analysis with historical tracking
   ```bash
   mvn sonar:sonar
   ```

4. **Iterative Improvement:** Fix issues and re-run analysis

### Tool Comparison

| Tool | Focus Area | Best For |
|------|-----------|----------|
| **SonarQube** | Comprehensive quality gates, security, maintainability | Overall code quality, security vulnerabilities, technical debt |
| **PMD** | Code patterns, design issues | Finding code smells, design problems, unused code |
| **SpotBugs** | Bug detection | Finding actual bugs, performance issues, security flaws |
| **Checkstyle** | Code style, formatting | Enforcing coding standards, consistency |

## Expected Findings

When analyzed with SonarQube, you should see:

- **High Cyclomatic Complexity** violations (multiple methods)
- **SQL Injection** vulnerabilities (Critical)
- **Hardcoded credentials** (Critical/Blocker)
- **Weak cryptography** (Critical)
- **Resource leaks** (Major)
- **Circular dependencies** (Major)
- **Code duplication** (Major)
- **Empty catch blocks** (Major)
- **Missing equals/hashCode** (Minor)
- **Code smells** (various severities)

## Learning Objectives

This project helps you:

1. Understand common code quality issues
2. Learn to identify code smells
3. Practice using static analysis tools
4. Recognize security vulnerabilities
5. Understand the impact of poor architecture decisions
6. Learn refactoring techniques

## Note

⚠️ **WARNING:** This code contains intentional security vulnerabilities and should NEVER be used in production. It is for educational purposes only.

## License

This project is provided as-is for educational purposes.

