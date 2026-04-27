# Quick Start Guide - WealthMax Login Selenium Automation

## 5-Minute Setup

### Step 1: Download ChromeDriver
1. Check your Chrome version: `Settings → About Chrome`
2. Download matching ChromeDriver from: https://chromedriver.chromium.org/
3. Extract and save to project root folder or add to PATH

### Step 2: Update Credentials
Edit `src/test/java/com/example/demo/UserManagement.java`:
```java
// Line ~92
String email = "admin@wealthmax.local";    // Your test email
String password = "YourPassword123";        // Your test password
String otp = "123456";                      // OTP from email (manual entry)
```

### Step 3: Run Tests
```bash
# Run all tests
mvn clean test

# Run specific test
mvn test -Dtest=UserManagement#testValidLogin
```

## How to Use OTP

### Option A: Manual Entry (Easiest)
1. Login manually to get OTP from email
2. Copy the 6-digit code
3. Update the OTP value in test:
```java
String otp = "123456"; // Your actual OTP
```
4. Run test within OTP expiration time (typically 5-10 minutes)

### Option B: Automatic Email Retrieval (Advanced)
Use the `OTPMailHelper` class to auto-retrieve OTP:

```java
// In your test method, before enterOTP()
OTPMailHelper mailHelper = new OTPMailHelper(
    "admin@wealthmax.local",
    "your-email-password"
);

String otp = mailHelper.getOTPWithRetry(5, 2000);  // Try 5 times, wait 2 seconds
if (otp != null) {
    enterOTP(otp);
    clickVerifyButton();
}
```

**For Gmail:**
1. Enable 2-Step Verification: https://myaccount.google.com/security
2. Generate App Password: https://myaccount.google.com/apppasswords
3. Use the 16-character password in OTPMailHelper

## Test Files

- **UserManagement.java** - Main test class with all test methods
- **OTPMailHelper.java** - Helper class for email OTP retrieval
- **testng.xml** - TestNG configuration file
- **SELENIUM_TEST_GUIDE.md** - Comprehensive documentation

## Test Methods Available

| Test Name | Purpose |
|-----------|---------|
| testLoginPageElements | Verify all login page components |
| testValidLogin | Test successful login with OTP |
| testLoginWithRememberMe | Test "Remember Me" checkbox |
| testInvalidLoginAttempt | Test error handling |
| testEmptyFieldValidation | Test form validation |
| testForgotPasswordLink | Test password recovery |
| testOTPPageElements | Verify OTP page structure |
| testOTPVerificationSuccess | Test successful OTP entry |
| testOTPVerificationInvalid | Test invalid OTP handling |
| testOTPResendCode | Test resending OTP |
| testOTPChangeEmail | Test changing email |

## Helper Methods Available

```java
// Manual OTP entry
enterOTP("123456");

// Click buttons
clickVerifyButton();
clickResendCodeLink();
clickChangeEmailLink();

// Status checks
isOTPPageDisplayed();
getOTPTimerValue();
getEmailOnOTPPage();

// Complete login
completeLoginWithOTP("email", "password", "otp");
```

## Common Issues & Solutions

| Issue | Solution |
|-------|----------|
| Chrome driver not found | Download ChromeDriver matching your Chrome version |
| "Element not found" error | Check XPath selectors match current UI |
| Tests timing out | Increase `WAIT_TIMEOUT` value |
| OTP not entered correctly | Verify OTP has 6 digits and hasn't expired |

## Running Tests in Different Modes

### Headless Mode (CI/CD)
```java
// Add to setUp() method
ChromeOptions options = new ChromeOptions();
options.addArgument("--headless");
driver = new ChromeDriver(options);
```

### Run with Detailed Logging
```bash
mvn test -X
```

### Run Single Test
```bash
mvn test -Dtest=UserManagement#testValidLogin
```

### Run Test Group
```bash
mvn test -Dsuites=testng.xml
```

## Debugging Tips

1. **Inspect Elements**: Press F12 in browser to find XPath
2. **Screenshots**: Add after failed tests:
   ```java
   File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
   FileUtils.copyFile(screenshot, new File("screenshot.png"));
   ```
3. **Print Debug Info**:
   ```java
   System.out.println("Current URL: " + driver.getCurrentUrl());
   System.out.println("Page Title: " + driver.getTitle());
   ```
4. **Increase Wait Time**: Change `WAIT_TIMEOUT = 10;` to `WAIT_TIMEOUT = 20;`

## Next Steps

1. ✅ Setup ChromeDriver
2. ✅ Update test credentials
3. ✅ Run first test: `mvn test -Dtest=UserManagement#testLoginPageElements`
4. ✅ Run all tests: `mvn clean test`
5. ✅ View test reports in `target/surefire-reports/`

## Project Structure
```
demo/
├── src/
│   └── test/java/com/example/demo/
│       ├── UserManagement.java          ← Main test class
│       └── OTPMailHelper.java           ← Email OTP helper
├── testng.xml                           ← Test configuration
├── SELENIUM_TEST_GUIDE.md              ← Full documentation
├── pom.xml                              ← Maven dependencies
└── target/
    └── surefire-reports/                ← Test results
```

## Support

For detailed information, see `SELENIUM_TEST_GUIDE.md`

For issues:
1. Check browser console for JavaScript errors (F12)
2. Verify XPath selectors with DevTools
3. Check test credentials are correct
4. Verify OTP hasn't expired (usually 5-10 minutes)
5. Ensure internet connection is stable

## Quick Command Reference

```bash
# Install dependencies
mvn clean install

# Run all tests
mvn clean test

# Run specific test
mvn test -Dtest=UserManagement#testValidLogin

# Run with TestNG config
mvn test -Dsuites=testng.xml

# Skip tests during build
mvn clean install -DskipTests

# Run with debug output
mvn test -X

# Generate HTML report
mvn clean test
# Report: target/surefire-reports/index.html
```

Happy Testing! 🚀

