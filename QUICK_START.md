# Quick Start Guide

## Run All Analysis Tools

### Option 1: Use the Script (Easiest)

**macOS/Linux:**
```bash
./run-analysis.sh
```

**Windows:**
```cmd
run-analysis.bat
```

### Option 2: Use Maven Directly

```bash
mvn clean verify
```

This runs:
- ✅ Checkstyle (code style)
- ✅ PMD (code patterns)
- ✅ SpotBugs (bug detection)

## View Reports

After running analysis, view reports:

```bash
# Generate site with all reports
mvn site

# Open reports (macOS)
open target/site/index.html

# Open reports (Linux)
xdg-open target/site/index.html

# Open reports (Windows)
start target\site\index.html
```

## Run Individual Tools

```bash
# Checkstyle
mvn checkstyle:checkstyle
open target/site/checkstyle.html

# PMD
mvn pmd:pmd
open target/site/pmd.html

# SpotBugs
mvn spotbugs:spotbugs
open target/site/spotbugs.html

# SonarQube (requires token setup - see SONAR_CONFIG.md)
./sonar-run.sh
# Or: mvn sonar:sonar -Dsonar.host.url=http://localhost:9000 -Dsonar.login=YOUR_TOKEN
```

## SonarQube Setup

### Quick Setup (If you already have a token)

**Option 1: Use environment variable (recommended)**
```bash
export SONAR_TOKEN='your-token-here'
export SONAR_HOST_URL='http://localhost:9000'  # optional
./sonar-run.sh
```

**Option 2: Use helper script**
```bash
./sonar-run.sh your-token-here
```

**Option 3: Maven directly**
```bash
mvn sonar:sonar \
  -Dsonar.host.url=http://localhost:9000 \
  -Dsonar.login=your-token-here
```

See `SONAR_CONFIG.md` for detailed token configuration options.
See `ANALYSIS_SETUP.md` for SonarQube server setup instructions.

## What Each Tool Finds

| Tool | What It Detects |
|------|----------------|
| **Checkstyle** | Code style, formatting, naming conventions |
| **PMD** | Code smells, design issues, unused code |
| **SpotBugs** | Actual bugs, security issues, performance problems |
| **SonarQube** | Everything + quality gates, technical debt |

## Expected Results

This project intentionally contains:
- 🔴 **High cyclomatic complexity** (multiple methods)
- 🔴 **SQL injection vulnerabilities** (3+ locations)
- 🔴 **Hardcoded credentials** (multiple classes)
- 🔴 **Resource leaks** (unclosed connections/streams)
- 🔴 **Circular dependencies** (Service ↔ Controller ↔ Repository)
- 🟡 **Code duplication** (multiple methods)
- 🟡 **Empty catch blocks** (exception swallowing)
- 🟡 **Missing equals/hashCode** (User class)

All tools should detect these issues!

## Need Help?

- See `ANALYSIS_SETUP.md` for detailed setup instructions
- See `README.md` for project overview and issue documentation

