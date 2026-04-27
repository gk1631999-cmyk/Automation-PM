# Login Automation - Quick Start Guide

## What Was Created

### 1. **UserManagement.java** (Updated)
   - Clean, focused test for successful login with OTP
   - Single test method: `testSuccessfulLoginWithOTP()`
   - Comprehensive helper methods with error handling
   - Multiple fallback locators for element selection

### 2. **MailHandler.java** (New)
   - Centralized email/OTP handling
   - Currently returns hardcoded OTP: 123456
   - Ready for future email service integration
   - Helper methods for OTP extraction and cleanup

## Running the Test

```bash
# Navigate to project directory
cd C:\Users\Wealth Max\Downloads\demo\demo

# Run the test
mvn test -Dtest=UserManagement#testSuccessfulLoginWithOTP

# Or run with Maven
mvn clean test
```

## Test Flow Summary

```
Step 1: Navigate to login page
↓
Step 2: Enter Email (admin@wealthmax.local)
↓
Step 3: Enter Password (Admin@12345!)
↓
Step 4: Click Login Button
↓
Step 5: Wait for OTP Page
↓
Step 6: Enter OTP (123456) - 6 separate fields
↓
Step 7: Click Verify Button
↓
Step 8: Verify Dashboard Access
↓
✓ TEST PASSED
```

## Key Features

✓ Robust element selection with fallback locators
✓ Explicit waits (no Thread.sleep)
✓ Clear console output with step-by-step logging
✓ Comprehensive error handling
✓ Helper methods for maintainability
✓ Hardcoded OTP (123456) for testing
✓ Browser window maximization
✓ Proper setup and teardown

## Test Credentials

| Field    | Value                      |
|----------|----------------------------|
| Email    | admin@wealthmax.local      |
| Password | Admin@12345!               |
| OTP      | 123456                     |
| URL      | https://stageclcrm.wealthmaxcommercial.co.uk/login |

## Element Locators

| Element | Locator |
|---------|---------|
| Email Field | `//input[@type='email']` |
| Password Field | `//input[@type='password']` |
| Login Button | `//button[normalize-space()='Login']` (with fallbacks) |
| OTP Fields | `//input[@inputmode='numeric']` |
| Verify Button | `//button[normalize-space()='Verify']` (with fallbacks) |

## Configuration

- **Timeout**: 15 seconds for element waits
- **Browser**: Chrome (requires ChromeDriver 147.x)
- **Java Version**: JDK 21+
- **Selenium Version**: 4.35.0
- **TestNG Version**: 7.11.0

## Success Indicators

When the test passes, you'll see:

```
✓ Navigated to login page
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
  • OTP digit 3 entered
  • OTP digit 4 entered
  • OTP digit 5 entered
  • OTP digit 6 entered
✓ OTP entered: 123456
--- Step 6: Click Verify ---
✓ Verify button clicked
--- Step 7: Verify Dashboard Access ---
✓ Dashboard accessed: https://stageclcrm.wealthmaxcommercial.co.uk/dashboard
✓✓✓ LOGIN TEST PASSED ✓✓✓
```

## Troubleshooting

### Issue: Element Not Found
**Solution**: Check page structure using browser DevTools, update locators if HTML changed

### Issue: Timeout Exception
**Solution**: Increase WAIT_TIMEOUT constant, check network/page load time

### Issue: OTP Entry Fails
**Solution**: Verify 6 OTP input fields exist with `inputmode='numeric'`

### Issue: Chrome Driver Not Found
**Solution**: Selenium will auto-download ChromeDriver, ensure internet connection

## File Locations

```
C:\Users\Wealth Max\Downloads\demo\demo\
├── src\test\java\com\example\demo\
│   ├── UserManagement.java
│   └── MailHandler.java
├── LOGIN_AUTOMATION_GUIDE.md
└── pom.xml (already exists with dependencies)
```

## Dependencies Already in pom.xml

- selenium-java 4.35.0
- testng 7.11.0
- spring-boot-starter-test 3.5.5

## Next Steps

1. Run the test to verify it works
2. Customize credentials if needed
3. Extend with additional test cases
4. Integrate email service for dynamic OTP
5. Add more test scenarios (invalid login, etc.)

## Support & Documentation

- Full guide: See `LOGIN_AUTOMATION_GUIDE.md`
- Selenium docs: https://selenium.dev/documentation/
- TestNG docs: https://testng.org/doc/
- Current app URL: https://stageclcrm.wealthmaxcommercial.co.uk/login

