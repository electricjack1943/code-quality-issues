# Static Analysis Tools Setup Guide

This guide provides detailed setup instructions for each static analysis tool configured in this project.

## Table of Contents

1. [Quick Start](#quick-start)
2. [SonarQube Setup](#sonarqube-setup)
3. [PMD Setup](#pmd-setup)
4. [SpotBugs Setup](#spotbugs-setup)
5. [Checkstyle Setup](#checkstyle-setup)
6. [IDE Integration](#ide-integration)
7. [Troubleshooting](#troubleshooting)

## Quick Start

The easiest way to get started:

```bash
# 1. Compile the project
mvn clean compile

# 2. Run all static analysis tools
mvn verify

# 3. View reports
open target/site/index.html  # macOS
# or
xdg-open target/site/index.html  # Linux
```

## SonarQube Setup

### Option 1: SonarCloud (Recommended for Beginners)

SonarCloud is free for open-source projects and doesn't require local installation.

1. **Sign up:**
   - Go to [sonarcloud.io](https://sonarcloud.io)
   - Sign in with GitHub, GitLab, or Bitbucket

2. **Create a project:**
   - Click "Create Project"
   - Select your repository
   - Note your project key (e.g., `your-org_code-quality-issues`)

3. **Get your token:**
   - Go to My Account → Security
   - Generate a new token
   - Copy the token (you won't see it again!)

4. **Run analysis:**
   ```bash
   mvn clean verify sonar:sonar \
     -Dsonar.projectKey=your-project-key \
     -Dsonar.organization=your-org \
     -Dsonar.host.url=https://sonarcloud.io \
     -Dsonar.login=your-token
   ```

5. **View results:**
   - Go to your project on SonarCloud
   - Browse issues, code coverage, and quality metrics

### Option 2: Local SonarQube Server

1. **Download SonarQube:**
   ```bash
   # Download from https://www.sonarqube.org/downloads/
   # Or use Docker:
   docker run -d --name sonarqube -p 9000:9000 sonarqube:community
   ```

2. **Start SonarQube:**
   ```bash
   # Extract and run
   cd sonarqube/bin/[your-os]
   ./sonar.sh start
   
   # Or if using Docker:
   docker start sonarqube
   ```

3. **Access web interface:**
   - Open `http://localhost:9000`
   - Default credentials: `admin/admin`
   - Change password on first login

4. **Create a project:**
   - Click "Create Project"
   - Choose "Manually"
   - Project key: `code-quality-issues`
   - Display name: `Code Quality Issues Demo`

5. **Generate token:**
   - My Account → Security → Generate Token
   - Name: `maven-analysis`
   - Copy the token

6. **Run analysis:**
   ```bash
   mvn clean verify sonar:sonar \
     -Dsonar.host.url=http://localhost:9000 \
     -Dsonar.login=your-token
   ```

### SonarQube Configuration

The project includes `sonar-project.properties` with basic configuration. You can customize it or override with command-line parameters.

## PMD Setup

PMD is already configured in `pom.xml` and requires no additional setup.

### Running PMD

```bash
# Run PMD analysis
mvn pmd:pmd

# View HTML report
open target/site/pmd.html
```

### PMD Rules Configuration

PMD uses standard rulesets configured in `pom.xml`:
- **quickstart.xml** - Basic rules for common mistakes
- **unusedcode.xml** - Detects unused code
- **imports.xml** - Import-related issues
- **codesize.xml** - Code size and complexity
- **design.xml** - Design issues
- **coupling.xml** - Coupling problems
- **controversial.xml** - Controversial rules

### Customizing PMD Rules

To customize rules, create a custom ruleset file:

1. Create `pmd-ruleset.xml`:
```xml
<?xml version="1.0"?>
<ruleset name="Custom Rules"
    xmlns="http://pmd.sourceforge.net/ruleset/2.0.0"
    xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
    xsi:schemaLocation="http://pmd.sourceforge.net/ruleset/2.0.0
    https://pmd.sourceforge.io/ruleset_2_0_0.xsd">
    <description>Custom PMD rules</description>
    <rule ref="category/java/design.xml/CyclomaticComplexity">
        <properties>
            <property name="classReportLevel" value="80"/>
            <property name="methodReportLevel" value="10"/>
        </properties>
    </rule>
</ruleset>
```

2. Update `pom.xml` to reference your custom ruleset.

## SpotBugs Setup

SpotBugs is configured and ready to use.

### Running SpotBugs

```bash
# Run SpotBugs analysis
mvn spotbugs:check

# Generate and view HTML report
mvn spotbugs:spotbugs
open target/site/spotbugs.html

# Or use GUI (interactive)
mvn spotbugs:gui
```

### SpotBugs Configuration

The configuration in `pom.xml` includes:
- **Effort: Max** - Maximum analysis effort
- **Threshold: Low** - Report even low-confidence bugs
- **Include Filter:** Uses `spotbugs-include.xml` to include all bug categories

### Customizing SpotBugs

Edit `spotbugs-include.xml` to customize which bug categories to include/exclude.

Example - exclude specific bug patterns:
```xml
<FindBugsFilter>
    <Match>
        <Bug category="STYLE"/>
    </Match>
    <!-- Exclude specific bug types -->
    <Match>
        <Bug pattern="DM_STRING_CTOR"/>
    </Match>
</FindBugsFilter>
```

## Checkstyle Setup

Checkstyle is configured with a custom ruleset.

### Running Checkstyle

```bash
# Run Checkstyle
mvn checkstyle:check

# Generate HTML report
mvn checkstyle:checkstyle
open target/site/checkstyle.html
```

### Checkstyle Configuration

The `checkstyle.xml` file includes rules for:
- Naming conventions
- Code formatting
- Import organization
- Code structure
- Whitespace
- Missing methods (equals, hashCode, etc.)

### Customizing Checkstyle

Edit `checkstyle.xml` to add/remove rules. Common customizations:

- **Line length:** Modify `<property name="max" value="200"/>` in LineLength module
- **Method length:** Adjust max value in MethodLength module
- **Disable rules:** Comment out or remove unwanted rule modules

## IDE Integration

### IntelliJ IDEA

1. **PMD:**
   - Install "PMD Plugin" from Settings → Plugins
   - Right-click project → Run PMD

2. **SpotBugs:**
   - Install "SpotBugs" plugin
   - Right-click project → SpotBugs → Run SpotBugs

3. **Checkstyle:**
   - Install "Checkstyle-IDEA" plugin
   - Settings → Tools → Checkstyle
   - Add `checkstyle.xml` as configuration file

4. **SonarLint:**
   - Install "SonarLint" plugin
   - Automatically analyzes code as you type

### Eclipse

1. **PMD:**
   - Install PMD for Eclipse from Eclipse Marketplace
   - Right-click project → PMD → Check Code

2. **SpotBugs:**
   - Install SpotBugs Eclipse Plugin
   - Right-click project → SpotBugs → Find Bugs

3. **Checkstyle:**
   - Install Checkstyle Plug-in
   - Window → Preferences → Checkstyle
   - Import `checkstyle.xml`

### VS Code

1. **Install extensions:**
   - Java Extension Pack
   - SonarLint
   - Checkstyle for Java

2. **Configure:**
   - Add checkstyle configuration path in settings
   - SonarLint will work automatically

## Troubleshooting

### Maven Build Fails

**Issue:** Build fails with plugin errors

**Solution:**
```bash
# Update Maven to latest version
# Clear Maven cache
rm -rf ~/.m2/repository

# Try again
mvn clean install
```

### SonarQube Connection Issues

**Issue:** Cannot connect to SonarQube server

**Solution:**
- Verify SonarQube is running: `curl http://localhost:9000/api/system/status`
- Check firewall settings
- Verify token is correct
- For SonarCloud, ensure you're using `https://sonarcloud.io`

### PMD/SpotBugs No Issues Found

**Issue:** Tools report no issues but you know there are problems

**Solution:**
- Check that source files are compiled: `mvn clean compile`
- Verify source directory is correct in `pom.xml`
- Check tool configuration and rulesets

### Out of Memory Errors

**Issue:** Java heap space errors during analysis

**Solution:**
```bash
# Increase Maven memory
export MAVEN_OPTS="-Xmx2048m -XX:MaxPermSize=512m"

# Or run with more memory
mvn -Xmx2048m verify
```

### Reports Not Generated

**Issue:** HTML reports are missing

**Solution:**
```bash
# Generate site with all reports
mvn site

# Reports will be in target/site/
```

## Next Steps

1. Run all tools and review the reports
2. Identify the most critical issues
3. Prioritize fixes based on severity
4. Set up CI/CD integration for continuous analysis
5. Configure quality gates to prevent regressions

## Additional Resources

- [SonarQube Documentation](https://docs.sonarqube.org/)
- [PMD Documentation](https://pmd.github.io/)
- [SpotBugs Documentation](https://spotbugs.github.io/)
- [Checkstyle Documentation](https://checkstyle.sourceforge.io/)

