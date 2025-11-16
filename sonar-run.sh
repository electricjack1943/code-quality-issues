#!/bin/bash

# SonarQube Analysis Runner
# Uses token from environment variable or prompts for it

SONAR_URL="${SONAR_HOST_URL:-http://localhost:9000}"
SONAR_TOKEN="${SONAR_TOKEN:-}"

# Check if token is set
if [ -z "$SONAR_TOKEN" ]; then
    echo "SonarQube token not found in environment variable SONAR_TOKEN"
    echo ""
    echo "Option 1: Set environment variable (recommended):"
    echo "  export SONAR_TOKEN='your-token-here'"
    echo "  export SONAR_HOST_URL='http://localhost:9000'  # optional, defaults to localhost:9000"
    echo ""
    echo "Option 2: Pass token as argument:"
    echo "  $0 your-token-here"
    echo ""
    read -p "Enter your SonarQube token: " SONAR_TOKEN
    
    if [ -z "$SONAR_TOKEN" ]; then
        echo "Error: Token is required"
        exit 1
    fi
fi

# Allow token to be passed as first argument
if [ -n "$1" ]; then
    SONAR_TOKEN="$1"
fi

echo "Running SonarQube analysis..."
echo "Server: $SONAR_URL"
echo ""

mvn clean verify sonar:sonar \
  -Dsonar.host.url="$SONAR_URL" \
  -Dsonar.login="$SONAR_TOKEN"

if [ $? -eq 0 ]; then
    echo ""
    echo "✓ Analysis complete! View results at: $SONAR_URL"
else
    echo ""
    echo "✗ Analysis failed. Check the error messages above."
    exit 1
fi

