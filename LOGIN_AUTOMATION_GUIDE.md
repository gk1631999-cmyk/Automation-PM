hardcoded with 123456# Selenium Java Login Automation Guide

## Overview
This guide covers the Selenium Java automation script for testing the login page with email, password, and OTP verification.

## Prerequisites
- Java JDK 21+
- Maven 3.6+
- Selenium 4.35.0
- TestNG 7.11.0
- Chrome Driver 147.x

## Project Structure
```
src/test/java/com/example/demo/
├── UserManagement.java      # Main test class for login automation
├── MailHandler.java         # Email handler for OTP management
└── TestCaseCoverage.java    # Additional test coverage
```

## Test Flow

### Successful Login Test (testSuccessfulLoginWithOTP)
```
1. Enter Email: admin@wealthmax.local
   ↓
2. Enter Password: Admin@12345!
   ↓
3. Click Login Button
   ↓
4. Wait for OTP Page to Load
   ↓
5. Enter OTP: 123456 (hardcoded)
   ↓
6. Click Verify Button
   ↓
7. Verify Dashboard Access
```

## Test Credentials
- **Email**: admin@wealthmax.local
- **Password**: Admin@12345!
- **OTP**: 123456 (hardcoded)
- **Base URL**: https://stageclcrm.wealthmaxcommercial.co.uk/login

## Key Methods

### 1. enterEmail(String email)
Enters email in the email field with validation.

### 2. enterPassword(String password)
Enters password in the password field securely.

### 3. clickLoginButton()
Clicks the Login button with multiple fallback locators for robustness.

### 4. waitForOTPPage()
Waits for OTP page to appear with numeric input fields.

### 5. enterOTP(String otp)
Enters 6-digit OTP across 6 separate input fields.

### 6. clickVerifyButton()
Clicks the Verify button with fallback locators.

### 7. verifyDashboardAccess()
Verifies successful login by checking dashboard URL or page indicators.

## Locator Strategies

### Email Field
```xpath
//input[@type='email']
```

### Password Field
```xpath
//input[@type='password']
```

### Login Button (Multiple Fallbacks)
```xpath
//button[normalize-space()='Login']
//button[contains(text(), 'Login')]
//button[@type='submit']
```

### OTP Input Fields
```xpath
//input[@inputmode='numeric']
```

### Verify Button
```xpath
//button[normalize-space()='Verify']
//button[contains(text(), 'Verify')]
```

## Configuration

### Wait Timeout
- Default: 15 seconds
- Can be customized in setUp() method

### Browser
- Chrome Driver (recommended)
- Window maximized for better visibility

## Running the Tests

### Run Single Test
```bash
mvn test -Dtest=UserManagement#testSuccessfulLoginWithOTP
```

### Run All Tests
```bash
mvn test
```

### Run with TestNG
```bash
mvn surefire:test
```

## Error Handling

The script includes comprehensive error handling:
- Multiple locator fallbacks for element selection
- Try-catch blocks for each step
- Descriptive error messages for debugging
- Console output with ✓ (success) and ✗ (failure) indicators

## Troubleshooting

### Element Not Found
- Check if the page structure matches expected locators
- Use browser developer tools to inspect elements
- Update locators in the helper methods if page HTML changes

### Timeout Exceptions
- Increase WAIT_TIMEOUT if page loads slowly
- Check network connectivity
- Verify OTP page rendering

### OTP Entry Issues
- Ensure exactly 6 OTP fields exist on the page
- Verify numeric input type for OTP fields
- Check tab/focus behavior between fields

## Future Enhancements

1. **Email OTP Integration**
   - Connect to email service (IMAP/REST API)
   - Extract OTP dynamically from emails
   - Remove mail files after verification

2. **Data-Driven Testing**
   - Use Excel/CSV for multiple test credentials
   - Parameterized tests for different scenarios

3. **Screenshots & Reports**
   - Capture screenshots on failure
   - Generate HTML test reports
   - Add detailed logging

4. **Page Object Model**
   - Refactor to use Page Object Pattern
   - Separate page logic from test logic
   - Improve maintainability

5. **Additional Test Cases**
   - Invalid login attempts
   - Expired OTP handling
   - Resend OTP functionality
   - Remember me checkbox
   - Forgot password link

## Mail Handler Class

The `MailHandler` class provides OTP email management:

### Current Implementation
- Returns hardcoded OTP: 123456

### Future Implementation
```java
// Example of email polling
public static String getOTPFromEmail(String email, int timeoutSeconds) {
    // Connect to email service
    // Search for latest email from app
    // Extract OTP from email body
    // Return OTP code
}

public static void removeOTPFromEmail(String email) {
    // Delete or archive OTP email
    // Clean up mail files
}
```

## Best Practices

1. **Use Explicit Waits**
   - Always use WebDriverWait instead of Thread.sleep()

2. **Robust Locators**
   - Use multiple fallback locators
   - Prefer xpath/css selectors that are stable

3. **Error Messages**
   - Use descriptive error messages
   - Log each step for debugging

4. **Cleanup**
   - Always close driver in tearDown()
   - Implement proper exception handling

5. **Test Data**
   - Store credentials in constants
   - Consider externalizing to config files
   - Avoid hardcoding sensitive data in production

## Logging Output

Each test execution generates console output:
```
✓ Navigated to login page: https://stageclcrm.wealthmaxcommercial.co.uk/login
--- Step 1: Enter Email ---
✓ Email entered: admin@wealthmax.local
--- Step 2: Enter Password ---
✓ Password entered successfully
--- Step 3: Click Login ---
✓ Login button clicked
--- Step 4: Wait for OTP Page ---
✓ OTP page loaded
--- Step 5: Enter OTP ---
  • OTP digit 1 entered
  • OTP digit 2 entered
  ... (6 digits total)
✓ OTP entered: 123456
--- Step 6: Click Verify ---
✓ Verify button clicked
--- Step 7: Verify Dashboard Access ---
✓ Dashboard accessed: https://stageclcrm.wealthmaxcommercial.co.uk/dashboard
✓✓✓ LOGIN TEST PASSED ✓✓✓
```

## Support
For issues or enhancements, refer to the test execution logs and browser console output.

t 