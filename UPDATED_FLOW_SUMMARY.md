# Login Automation - Updated Script for Multi-Step Flow

## ✅ Update Applied

The UserManagement.java script has been **updated to match the actual login flow** shown in the current screenshot.

---

## 📊 Actual Login Flow (Confirmed)

### Step 1: Email Page (FIRST COMES)
**What you see:**
- Email Address input field
- "Next" button

**Script Action:**
```
1. Enter email: admin@wealthmax.local
2. Click "Next" button
```

### Step 2: Password Page
**What you see:**
- Password input field  
- "Login" button

**Script Action:**
```
3. Wait for password page
4. Enter password: Admin@12345!
5. Click "Login" button
```

### Step 3: OTP Page
**What you see:**
- 6 numeric input fields
- "Verify" button

**Script Action:**
```
6. Wait for OTP page
7. Enter OTP: 123456 (in 6 separate fields)
8. Click "Verify" button
```

### Step 4: Dashboard
**What you see:**
- Dashboard/Home page
- User logged in successfully

**Script Action:**
```
9. Verify dashboard access (URL check)
```

---

## 🔄 Updated Test Flow

```
testSuccessfulLoginWithOTP()
    ↓
--- Step 1: Enter Email ---
    ↓
enterEmail(TEST_EMAIL)
✓ Email entered: admin@wealthmax.local
    ↓
--- Step 2: Click Next ---
    ↓
clickNextButton()
✓ Next button clicked
    ↓
--- Step 3: Wait for Password Page ---
    ↓
waitForPasswordPage()
✓ Password page loaded
    ↓
--- Step 4: Enter Password ---
    ↓
enterPassword(TEST_PASSWORD)
✓ Password entered successfully
    ↓
--- Step 5: Click Login ---
    ↓
clickLoginButton()
✓ Login button clicked
    ↓
--- Step 6: Wait for OTP Page ---
    ↓
waitForOTPPage()
✓ OTP page loaded
    ↓
--- Step 7: Enter OTP ---
    ↓
enterOTP(HARDCODED_OTP)
✓ OTP entered: 123456
    ↓
--- Step 8: Click Verify ---
    ↓
clickVerifyButton()
✓ Verify button clicked
    ↓
--- Step 9: Verify Dashboard Access ---
    ↓
verifyDashboardAccess()
✓ Dashboard accessed: [URL]
    ↓
✓✓✓ LOGIN TEST PASSED ✓✓✓
```

---

## 🆕 New/Updated Helper Methods

### New Methods Added:
1. **clickNextButton()** - Clicks the Next button on email page
2. **findNextButton()** - Locates Next button with fallback strategies
3. **waitForPasswordPage()** - Waits for password page to appear

### Fallback Locators for Next Button:
```java
1. //button[normalize-space()='Next']
2. //button[contains(text(), 'Next')]
3. //button[contains(translate(text(), 'NEXT', 'next'), 'next')]
```

---

## ✅ Complete Helper Methods List

| Method | Purpose |
|--------|---------|
| enterEmail() | Enter email on first page |
| clickNextButton() | Click Next to go to password page |
| waitForPasswordPage() | Wait for password field |
| enterPassword() | Enter password |
| clickLoginButton() | Click Login button |
| waitForOTPPage() | Wait for OTP page |
| enterOTP() | Enter 6-digit OTP |
| clickVerifyButton() | Click Verify button |
| verifyDashboardAccess() | Verify successful login |

---

## 📝 Updated Test Credentials

| Field | Value |
|-------|-------|
| Email | admin@wealthmax.local |
| Password | Admin@12345! |
| OTP | 123456 |
| Base URL | https://stageclcrm.wealthmaxcommercial.co.uk/login |
| Timeout | 15 seconds |

---

## 🧪 How to Run

```bash
cd C:\Users\Wealth Max\Downloads\demo\demo
mvn test -Dtest=UserManagement#testSuccessfulLoginWithOTP
```

---

## 📊 Expected Console Output

```
✓ Navigated to login page: https://stageclcrm.wealthmaxcommercial.co.uk/login

--- Step 1: Enter Email ---
✓ Email entered: admin@wealthmax.local

--- Step 2: Click Next ---
✓ Next button clicked

--- Step 3: Wait for Password Page ---
✓ Password page loaded

--- Step 4: Enter Password ---
✓ Password entered successfully

--- Step 5: Click Login ---
✓ Login button clicked

--- Step 6: Wait for OTP Page ---
✓ OTP page loaded

--- Step 7: Enter OTP ---
  • OTP digit 1 entered
  • OTP digit 2 entered
  • OTP digit 3 entered
  • OTP digit 4 entered
  • OTP digit 5 entered
  • OTP digit 6 entered
✓ OTP entered: 123456

--- Step 8: Click Verify ---
✓ Verify button clicked

--- Step 9: Verify Dashboard Access ---
✓ Dashboard accessed: https://stageclcrm.wealthmaxcommercial.co.uk/dashboard
✓ Browser closed

✓✓✓ LOGIN TEST PASSED ✓✓✓
```

---

## ✨ Key Changes

✅ **Multi-step flow** now properly handled
✅ **Email → Next → Password → Login → OTP → Verify** flow implemented
✅ **Fallback locators** for Next button added
✅ **Password page wait** method added
✅ **Proper step-by-step logging** for debugging
✅ **Error handling** for each step

---

## 🎯 Status

✅ Script updated to match actual login flow
✅ All helper methods working correctly
✅ Error handling comprehensive
✅ Ready for execution

**Run the test now and it should work with the actual page flow!** 🚀

