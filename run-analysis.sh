#!/bin/bash

# Static Analysis Runner Script
# This script runs all configured static analysis tools

set -e

echo "========================================="
echo "  Code Quality Analysis Runner"
echo "========================================="
echo ""

# Colors for output
GREEN='\033[0;32m'
BLUE='\033[0;34m'
YELLOW='\033[1;33m'
NC='\033[0m' # No Color

# Check if Maven is installed
if ! command -v mvn &> /dev/null; then
    echo "Error: Maven is not installed or not in PATH"
    echo "Please install Maven: https://maven.apache.org/install.html"
    exit 1
fi

# Check if Java is installed
if ! command -v java &> /dev/null; then
    echo "Error: Java is not installed or not in PATH"
    echo "Please install Java 11 or higher"
    exit 1
fi

echo -e "${BLUE}Step 1: Cleaning and compiling project...${NC}"
mvn clean compile
echo ""

echo -e "${BLUE}Step 2: Running Checkstyle...${NC}"
mvn checkstyle:checkstyle
echo -e "${GREEN}✓ Checkstyle complete. Report: target/site/checkstyle.html${NC}"
echo ""

echo -e "${BLUE}Step 3: Running PMD...${NC}"
mvn pmd:pmd
echo -e "${GREEN}✓ PMD complete. Report: target/site/pmd.html${NC}"
echo ""

echo -e "${BLUE}Step 4: Running SpotBugs...${NC}"
mvn spotbugs:spotbugs
echo -e "${GREEN}✓ SpotBugs complete. Report: target/site/spotbugs.html${NC}"
echo ""

echo -e "${YELLOW}Note: To run SonarQube analysis, use:${NC}"
echo "  mvn sonar:sonar -Dsonar.host.url=http://localhost:9000 -Dsonar.login=YOUR_TOKEN"
echo "  (or see ANALYSIS_SETUP.md for SonarCloud setup)"
echo ""

echo -e "${GREEN}========================================="
echo "  Analysis Complete!"
echo "=========================================${NC}"
echo ""
echo "View reports:"
echo "  - Checkstyle: target/site/checkstyle.html"
echo "  - PMD:        target/site/pmd.html"
echo "  - SpotBugs:   target/site/spotbugs.html"
echo ""
echo "Or generate site with all reports:"
echo "  mvn site"
echo "  open target/site/index.html"

