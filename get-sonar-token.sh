#!/bin/bash

# Helper script to get SonarQube token and run analysis

echo "========================================="
echo "  SonarQube Token Setup Helper"
echo "========================================="
echo ""

SONAR_URL="${1:-http://localhost:9000}"

echo "Step 1: Check if SonarQube is running..."
if curl -s "$SONAR_URL/api/system/status" > /dev/null 2>&1; then
    echo "✓ SonarQube is running at $SONAR_URL"
else
    echo "✗ Cannot connect to SonarQube at $SONAR_URL"
    echo ""
    echo "Please:"
    echo "  1. Start your SonarQube server"
    echo "  2. Or provide the correct URL:"
    echo "     $0 http://your-sonar-url:9000"
    exit 1
fi

echo ""
echo "Step 2: Get your SonarQube token"
echo ""
echo "To get your token:"
echo "  1. Open $SONAR_URL in your browser"
echo "  2. Log in (default: admin/admin)"
echo "  3. Go to: My Account → Security"
echo "  4. Generate a new token (name it 'maven-analysis')"
echo "  5. Copy the token (you won't see it again!)"
echo ""
read -p "Paste your token here: " SONAR_TOKEN

if [ -z "$SONAR_TOKEN" ]; then
    echo "Error: Token cannot be empty"
    exit 1
fi

echo ""
echo "Step 3: Running SonarQube analysis..."
echo ""

mvn clean verify sonar:sonar \
  -Dsonar.host.url="$SONAR_URL" \
  -Dsonar.login="$SONAR_TOKEN"

if [ $? -eq 0 ]; then
    echo ""
    echo "✓ Analysis complete!"
    echo ""
    echo "View results at: $SONAR_URL"
    echo ""
    echo "To run again, use:"
    echo "  mvn sonar:sonar -Dsonar.host.url=$SONAR_URL -Dsonar.login=$SONAR_TOKEN"
    echo ""
    echo "Or save token to environment variable:"
    echo "  export SONAR_TOKEN='$SONAR_TOKEN'"
    echo "  mvn sonar:sonar -Dsonar.host.url=$SONAR_URL -Dsonar.login=\$SONAR_TOKEN"
else
    echo ""
    echo "✗ Analysis failed. Check the error messages above."
    exit 1
fi

