# SonarQube Token Configuration Guide

There are several ways to configure your SonarQube token. Choose the method that best fits your workflow.

## ⚠️ Security Note

**Never commit your SonarQube token to git!** Always use one of the secure methods below.

## Method 1: Environment Variables (Recommended)

This is the most secure and convenient method.

### macOS/Linux

Add to your `~/.zshrc` or `~/.bashrc`:

```bash
export SONAR_TOKEN='your-token-here'
export SONAR_HOST_URL='http://localhost:9000'  # optional, defaults to localhost:9000
```

Then reload your shell:
```bash
source ~/.zshrc  # or source ~/.bashrc
```

### Windows

**PowerShell:**
```powershell
$env:SONAR_TOKEN='your-token-here'
$env:SONAR_HOST_URL='http://localhost:9000'
```

**Command Prompt:**
```cmd
set SONAR_TOKEN=your-token-here
set SONAR_HOST_URL=http://localhost:9000
```

**Permanent (Windows):**
1. Open System Properties → Environment Variables
2. Add `SONAR_TOKEN` and `SONAR_HOST_URL` as user variables

### Run Analysis

Once set, you can use the helper script:
```bash
./sonar-run.sh
```

Or run Maven directly:
```bash
mvn sonar:sonar \
  -Dsonar.host.url="${SONAR_HOST_URL:-http://localhost:9000}" \
  -Dsonar.login="${SONAR_TOKEN}"
```

## Method 2: Maven settings.xml (Secure, User-Specific)

This stores the token in your Maven settings file (not in the project).

### Location

- **macOS/Linux:** `~/.m2/settings.xml`
- **Windows:** `%USERPROFILE%\.m2\settings.xml`

### Configuration

Create or edit `~/.m2/settings.xml`:

```xml
<settings>
    <profiles>
        <profile>
            <id>sonar</id>
            <properties>
                <sonar.host.url>http://localhost:9000</sonar.host.url>
                <sonar.login>your-token-here</sonar.login>
            </properties>
        </profile>
    </profiles>
    <activeProfiles>
        <activeProfile>sonar</activeProfile>
    </activeProfiles>
</settings>
```

### Run Analysis

```bash
mvn sonar:sonar
```

Maven will automatically use the token from settings.xml.

## Method 3: Command Line Parameter (Simple, but Less Convenient)

Pass the token directly when running Maven:

```bash
mvn sonar:sonar \
  -Dsonar.host.url=http://localhost:9000 \
  -Dsonar.login=your-token-here
```

**Note:** This requires typing the token each time (or using shell history).

## Method 4: Using the Helper Script

The project includes `sonar-run.sh` which can:
- Use environment variables if set
- Prompt for token if not set
- Accept token as command-line argument

```bash
# If SONAR_TOKEN is set in environment
./sonar-run.sh

# Or pass token as argument
./sonar-run.sh your-token-here
```

## Quick Setup (One-Time)

### macOS/Linux

```bash
# 1. Add to your shell config
echo 'export SONAR_TOKEN="your-token-here"' >> ~/.zshrc
echo 'export SONAR_HOST_URL="http://localhost:9000"' >> ~/.zshrc

# 2. Reload shell
source ~/.zshrc

# 3. Verify
echo $SONAR_TOKEN

# 4. Run analysis
./sonar-run.sh
```

### Windows (PowerShell)

```powershell
# 1. Set environment variable (current session)
$env:SONAR_TOKEN='your-token-here'
$env:SONAR_HOST_URL='http://localhost:9000'

# 2. Make permanent
[System.Environment]::SetEnvironmentVariable('SONAR_TOKEN', 'your-token-here', 'User')
[System.Environment]::SetEnvironmentVariable('SONAR_HOST_URL', 'http://localhost:9000', 'User')

# 3. Run analysis
mvn sonar:sonar
```

## Verify Your Configuration

Test that your token works:

```bash
# Check if SonarQube is accessible
curl http://localhost:9000/api/system/status

# Test authentication (replace YOUR_TOKEN)
curl -u YOUR_TOKEN: http://localhost:9000/api/authentication/validate
```

## Troubleshooting

### "Authentication failed"

- Verify your token is correct
- Check that SonarQube server is running
- Ensure the token hasn't expired (regenerate if needed)

### "Connection refused"

- Verify SonarQube is running: `curl http://localhost:9000/api/system/status`
- Check the URL is correct (default is `http://localhost:9000`)
- If using a different port, update `SONAR_HOST_URL`

### Token not found

- Verify environment variable is set: `echo $SONAR_TOKEN`
- Make sure you reloaded your shell after setting it
- Check for typos in variable name

## Recommended Approach

For local development, I recommend **Method 1 (Environment Variables)** because:
- ✅ Secure (not in git)
- ✅ Convenient (set once, use everywhere)
- ✅ Works across all projects
- ✅ Easy to update

For CI/CD pipelines, use environment variables or secrets management provided by your CI platform.

