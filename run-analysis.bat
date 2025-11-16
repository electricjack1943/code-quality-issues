@echo off
REM Static Analysis Runner Script for Windows
REM This script runs all configured static analysis tools

echo =========================================
echo   Code Quality Analysis Runner
echo =========================================
echo.

REM Check if Maven is installed
where mvn >nul 2>nul
if %ERRORLEVEL% NEQ 0 (
    echo Error: Maven is not installed or not in PATH
    echo Please install Maven: https://maven.apache.org/install.html
    exit /b 1
)

REM Check if Java is installed
where java >nul 2>nul
if %ERRORLEVEL% NEQ 0 (
    echo Error: Java is not installed or not in PATH
    echo Please install Java 11 or higher
    exit /b 1
)

echo Step 1: Cleaning and compiling project...
call mvn clean compile
echo.

echo Step 2: Running Checkstyle...
call mvn checkstyle:checkstyle
echo [OK] Checkstyle complete. Report: target\site\checkstyle.html
echo.

echo Step 3: Running PMD...
call mvn pmd:pmd
echo [OK] PMD complete. Report: target\site\pmd.html
echo.

echo Step 4: Running SpotBugs...
call mvn spotbugs:spotbugs
echo [OK] SpotBugs complete. Report: target\site\spotbugs.html
echo.

echo Note: To run SonarQube analysis, use:
echo   mvn sonar:sonar -Dsonar.host.url=http://localhost:9000 -Dsonar.login=YOUR_TOKEN
echo   (or see ANALYSIS_SETUP.md for SonarCloud setup)
echo.

echo =========================================
echo   Analysis Complete!
echo =========================================
echo.
echo View reports:
echo   - Checkstyle: target\site\checkstyle.html
echo   - PMD:        target\site\pmd.html
echo   - SpotBugs:   target\site\spotbugs.html
echo.
echo Or generate site with all reports:
echo   mvn site
echo   start target\site\index.html

