# Selenium Login Automation - Visual Flow Guide

## 🔄 Complete Test Execution Flow

```
┌─────────────────────────────────────────────────────────────────┐
│                    TEST EXECUTION START                          │
└────────────────────────┬─────────────────────────────────���──────┘
                         │
                         ▼
┌─────────────────────────────────────────────────────────────────┐
│  @BeforeClass: setUp()                                          │
│  ├─ Initialize ChromeDriver                                    │
│  ├─ Create WebDriverWait (15 seconds)                          │
│  ├─ Maximize browser window                                    │
│  └─ Navigate to: https://stageclcrm.wealthmax...               │
└────────────────┬────────────────────────────────────────────────┘
                 │
                 ▼
    ┌────────────────────────────┐
    │  @Test Method Starts       │
    │  testSuccessfulLoginWithOTP │
    └────────────┬───────────────┘
                 │
    ╔════════════╩════════════╗
    ║  STEP-BY-STEP EXECUTION  ║
    ╚════════════╦════════════╝
                 │
                 ▼
    ┌─────────────────────────────────┐
    │  STEP 1: Enter Email            │
    ├─────────────────────────────────┤
    │  Element: //input[@type='email']│
    │  Input: admin@wealthmax.local   │
    │  Output: "✓ Email entered"      │
    └────────────┬────────────────────┘
                 │
                 ▼
    ┌─────────────────────────────────┐
    │  STEP 2: Enter Password         │
    ├─────────────────────────────────┤
    │  Element: //input[@type='...']  │
    │  Input: Admin@12345!            │
    │  Output: "✓ Password entered"   │
    └────────────┬────────────────────┘
                 │
                 ▼
    ┌─────────────────────────���───────┐
    │  STEP 3: Click Login Button     │
    ├─────────────────────────────────┤
    │  Element: //button[...Login]    │
    │  Action: Click                  │
    │  Output: "✓ Login button clicked│
    └────────────┬────────────────────┘
                 │
                 ▼
    ┌─────────────────────────────────┐
    │  STEP 4: Wait for OTP Page      │
    ├─────────────────────────────────┤
    │  Element: //input[inputmode=... │
    │  Action: Wait for presence      │
    │  Output: "✓ OTP page loaded"    │
    └────────────┬────────────────────┘
                 │
                 ▼
    ┌─────────────────────────────────┐
    │  STEP 5: Enter OTP (6 digits)   │
    ├─────────────────────────────────┤
    │  Digit 1: 1  (in field 1)       │
    │  Digit 2: 2  (in field 2)       │
    │  Digit 3: 3  (in field 3)       │
    │  Digit 4: 4  (in field 4)       │
    │  Digit 5: 5  (in field 5)       │
    │  Digit 6: 6  (in field 6)       │
    │  Output: "✓ OTP entered: 123456"│
    └────────────┬────────────────────┘
                 │
                 ▼
    ┌─────────────────────────────────┐
    │  STEP 6: Click Verify Button    │
    ├─────────────────────────────────┤
    │  Element: //button[...Verify]   │
    │  Action: Click                  │
    ��  Output: "✓ Verify button clicked
    └────────────┬────────────────────┘
                 │
                 ▼
    ┌─────────────��────────────────────┐
    │  STEP 7: Verify Dashboard Access │
    ├──────────────────────────────────┤
    │  Action: Check URL for 'dashboard'
    │  Action: Verify not on 'login'   │
    │  Output: "✓ Dashboard accessed"  │
    └────────────┬─────────────────────┘
                 │
                 ▼
    ┌─────────────────────────────────┐
    │  ✓✓✓ TEST PASSED ✓✓✓           │
    └────────────┬────────────────────┘
                 │
                 ▼
┌─────────────────────────────────────────────────────────────────┐
│  @AfterClass: tearDown()                                        │
│  ├─ Close browser/driver                                       │
│  └─ Print: "✓ Browser closed"                                  │
└────────────────────────┬────────────────────────────────────────┘
                         │
                         ▼
┌─────��───────────────────────────────────────────────────────────┐
│                    TEST EXECUTION COMPLETE                      │
└────────────────────────────────���────────────────────────────────┘
```

---

## 📊 Console Output Structure

```
15:23:22.048 [main] INFO org.testng.internal.Utils
[TestNG] Running...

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
  • OTP digit 3 entered
  • OTP digit 4 entered
  • OTP digit 5 entered
  • OTP digit 6 entered
✓ OTP entered: 123456

--- Step 6: Click Verify ---
✓ Verify button clicked

--- Step 7: Verify Dashboard Access ---
✓ Dashboard accessed: https://stageclcrm.wealthmaxcommercial.co.uk/dashboard
✓ Browser closed

✓✓✓ LOGIN TEST PASSED ✓✓✓

===============================================
Default Suite
Total tests run: 1, Passes: 1, Failures: 0, Skips: 0
===============================================
```

---

## 🗂️ File Organization

```
project/
│
├── Documentation Files
│   ├── README.md                              (Main project overview)
│   ├── LOGIN_AUTOMATION_GUIDE.md              (Comprehensive guide)
│   ├── LOGIN_AUTOMATION_QUICK_START.md        (Quick reference)
│   ├── AUTOMATION_IMPLEMENTATION_SUMMARY.md   (Full details)
│   ├── COMPLETION_CHECKLIST.md                (Verification)
│   └── VISUAL_FLOW_GUIDE.md                   (This file)
│
├── Test Source Code
│   └── src/test/java/com/example/demo/
│       ├── UserManagement.java                 (Main test class)
│       ├── MailHandler.java                    (Email handler)
│       └── MailHandlerExamples.java            (Reference examples)
│
├── Configuration
│   ├── pom.xml                                 (Dependencies)
│   └── testng.xml                              (Test configuration)
│
└── Build Artifacts
    └── target/                                 (Compiled classes)
```

---

## 🔀 Element Interaction Diagram

```
┌──────────────────────────────────────────────────────────────┐
│                      Login Page                               │
│                                                               │
│  ┌────────────────────────────────────────────────────────┐ │
│  │  Email Input Field                                     │ │
│  │  [admin@wealthmax.local________________________]        │ │
│  │  Locator: //input[@type='email']                       │ │
│  └────────────────────────────────────────────────────────┘ │
│                                                               │
│  ┌────────────────────────────────────────────────────────┐ │
│  │  Password Input Field                                  │ │
│  │  [●●●●●●●●●●●●●●●●]                                   │ │
│  │  Locator: //input[@type='password']                    │ │
│  └────────────────────────────────────────────────────────┘ │
│                                                               │
│  ┌────────────────────────────────────────────────────────┐ │
│  │              [   Login Button   ]                      │ │
│  │              Locators:                                 │ │
│  │              1. //button[normalize-space()='Login']    │ │
│  │              2. //button[contains(text(), 'Login')]    │ │
│  │              3. //button[@type='submit']               │ │
│  └────────────────────────────────────────────────────────┘ │
│                                                               │
└──────────────────────────────────────────────��───────────────┘
                                │
                                │ Click
                                ▼
┌──────────────────────────────────────────────────────────────┐
│                      OTP Verification Page                    │
│                                                               │
│  Enter the 6-digit code:                                    │
│  ┌──┐ ┌──┐ ┌──┐ ┌──┐ ┌──┐ ┌──┐                             │
│  │ 1│ │ 2│ │ 3│ │ 4│ │ 5│ │ 6│                             │
│  └──┘ └──┘ └──┘ └──┘ └──┘ └──┘                             │
│  Locator: //input[@inputmode='numeric']                     │
│                                                               │
│  ┌────────────────────────────────────────────────────────┐ │
│  │            [   Verify Button   ]                       │ │
│  │            Locators:                                  │ │
│  │            1. //button[normalize-space()='Verify']    │ │
│  │            2. //button[contains(text(), 'Verify')]    │ │
│  │            3. //button[@type='submit']                │ │
│  └─────────────��──────────────────────────────────────────┘ │
│                                                               │
└──────────────────────────────────────────────────────────────┘
                                │
                                │ Click
                                ▼
┌──────────────────────────────────────────────────────────────┐
│                      Dashboard Page                           │
│                                                               │
│  Welcome to CRM Dashboard                                   │
│  User: admin@wealthmax.local                                │
│  ✓ Successfully Logged In                                   │
│                                                               │
│  [Navigation Menu]                                          │
│  [Dashboard Widgets]                                        │
│  [Data Tables]                                              │
│                                                               │
│  URL Verification: contains 'dashboard' or 'home'           │
│                                                               │
└──────────────────────────────────────────────────────────────┘
```

---

## 🔄 Helper Methods Call Chain

```
testSuccessfulLoginWithOTP()
    │
    ├─ enterEmail(TEST_EMAIL)
    │   ├─ wait.until(presenceOfElementLocated())
    │   ├─ emailField.clear()
    │   ├─ emailField.sendKeys()
    │   └─ System.out.println("✓ Email entered")
    │
    ├─ enterPassword(TEST_PASSWORD)
    │   ├─ wait.until(presenceOfElementLocated())
    │   ├─ passwordField.clear()
    │   ├─ passwordField.sendKeys()
    │   └─ System.out.println("✓ Password entered")
    │
    ├─ clickLoginButton()
    │   ├─ findLoginButton() [with fallbacks]
    │   ├─ wait.until(elementToBeClickable())
    │   ├─ loginButton.click()
    │   └─ System.out.println("�� Login button clicked")
    │
    ├─ waitForOTPPage()
    │   ├─ wait.until(presenceOfElementLocated())
    │   └─ System.out.println("✓ OTP page loaded")
    │
    ├─ enterOTP(HARDCODED_OTP)
    │   ├─ wait.until(presenceOfAllElementsLocatedBy())
    │   ├─ Loop through 6 fields
    │   │  ├─ field.click()
    │   │  ├─ field.clear()
    │   │  ├─ field.sendKeys(digit)
    │   │  └─ System.out.println("• OTP digit X entered")
    │   └─ System.out.println("✓ OTP entered")
    │
    ├─ clickVerifyButton()
    │   ├─ findVerifyButton() [with fallbacks]
    │   ├─ wait.until(elementToBeClickable())
    │   ├─ verifyButton.click()
    │   └─ System.out.println("✓ Verify button clicked")
    │
    └─ verifyDashboardAccess()
        ├─ wait.until(or conditions)
        │  ├─ urlContains("dashboard")
        │  ├─ urlContains("home")
        │  └─ presenceOfElementLocated()
        ├─ driver.getCurrentUrl()
        ├─ Assert.assertNotNull()
        ├─ Assert.assertFalse("login")
        └─ System.out.println("✓ Dashboard accessed")
```

---

## ⏱️ Timing Diagram

```
Timeline of Test Execution:

Test Start
    │
    ├─ [0s] setUp() - Browser initialization
    │
    ├─ [1s] Test method starts
    │
    ├─ [2s] Step 1 - Email entry (fast)
    │        └─ ~500ms
    │
    ├─ [2.5s] Step 2 - Password entry (fast)
    │          └─ ~500ms
    │
    ├─ [3s] Step 3 - Click Login (network request)
    │       └─ ~1-2s for page processing
    │
    ├─ [5s] Step 4 - Wait for OTP page
    │       └─ May wait up to 15s (server processing)
    │
    ├─ [6s] Step 5 - Enter OTP in 6 fields
    │       └─ ~1s (6 × ~170ms per field)
    │
    ├─ [7s] Step 6 - Click Verify (network request)
    │       └─ ~1-2s for verification
    │
    ├─ [9s] Step 7 - Verify dashboard access
    │       └─ ~1s page load + verification
    │
    ├─ [10s] Test passes
    │
    └─ [10.5s] tearDown() - Browser cleanup
                └─ ~500ms

Total Duration: ~10-11 seconds
```

---

## 🛡️ Error Handling Flow

```
┌─────────────────────────────────┐
│  Try Block Starts               │
└────────────┬────────────────────┘
             │
             ▼
    ┌─────────────────┐
    │  Execute Step   │
    │  (e.g., Click)  │
    └────────┬────────┘
             │
    ┌────────▼────────┐
    │ Success?        │
    └────────┬────────┘
             │
       ┌─────┴─────┐
       │           │
      YES          NO
       │           │
       ▼           ▼
    Continue   ┌──────────────────┐
               │ Catch Exception  │
               └────────┬─────────┘
                        │
                        ▼
                   ┌──────────────────────┐
                   │ Print Error Message  │
                   │ "✗ Failed to..."     │
                   └────────┬─────────────┘
                            │
                            ▼
                   ┌──────────────────────┐
                   │ Throw RuntimeException
                   │ with original error  │
                   └────────┬─────────────┘
                            │
                            ▼
                   ┌──────────────────────┐
                   │ Print Final Status   │
                   │ "✗✗✗ TEST FAILED"    │
                   └────────┬─────────────┘
                            │
                            ▼
                   ┌──────────────────────┐
                   │ Test Fails (RED)     │
                   └──────────────────────┘
```

---

## 📱 Browser Interaction Summary

```
Browser State Transitions:

INITIAL STATE
    │
    ├─ URL: about:blank
    └─ No DOM elements
        │
        ▼
NAVIGATING TO LOGIN
    │
    ├─ URL: https://stageclcrm.wealthmax.../login
    ├─ Page Load: ~2-3 seconds
    └─ Wait for DOM ready
        │
        ▼
LOGIN PAGE READY
    │
    ├─ Email field: [DISPLAYED & ENABLED]
    ├─ Password field: [DISPLAYED & ENABLED]
    ├─ Login button: [DISPLAYED & ENABLED]
    └─ All fields ready for interaction
        │
        ▼
FORM SUBMISSION
    │
    ├─ Email field: [FILLED]
    ├─ Password field: [FILLED]
    ├─ Login button: [CLICKED]
    └─ Request sent to server (~1-2s processing)
        │
        ▼
OTP PAGE LOAD
    │
    ├─ URL: https://stageclcrm.wealthmax.../otp
    ├─ OTP fields: [DISPLAYED & ENABLED] ×6
    ├─ Verify button: [DISPLAYED & ENABLED]
    └─ All fields ready for OTP entry
        │
        ▼
OTP SUBMISSION
    │
    ├─ OTP fields: [FILLED WITH 123456]
    ├─ Verify button: [CLICKED]
    └─ Request sent to server (~1-2s processing)
        │
        ▼
DASHBOARD
    │
    ├─ URL: https://stageclcrm.wealthmax.../dashboard
    ├─ User logged in: [TRUE]
    ├─ Test verification: [PASSED]
    └─ Browser can be closed
        │
        ▼
TEST COMPLETE
```

---

## 🎯 Key Milestones

```
┌─────────────────────────────────────────────────────┐
│ MILESTONE 1: Environment Ready                       │
│ ✓ Java JDK installed & configured                  │
│ ✓ Maven installed & working                        │
│ ✓ Chrome browser installed                         │
│ ✓ Project files in place                           │
└─────────────────────────────────────────────────────┘

┌─────────────────────────────────────────────────────┐
│ MILESTONE 2: Test Ready                             │
│ ✓ Code compiled without errors                     │
│ ✓ All dependencies resolved                        │
│ ✓ Test method identified                           │
│ ✓ Configuration verified                           │
└─────────────────────────────────────────────────────┘

┌─────────────────────────────────────────────────────┐
│ MILESTONE 3: Test Execution                         │
│ ✓ Browser launched                                 │
│ ✓ All steps executed                               │
│ ✓ Console output matches expected                  │
│ ✓ Dashboard verified                               │
└─────────────────────────────────────────────────────┘

┌─────────────────────────────────────────────────────┐
│ MILESTONE 4: Test Complete                          │
│ ✓ All assertions passed                            │
│ ✓ No exceptions thrown                             │
�� ✓ Browser closed cleanly                           │
│ ✓ Test marked as PASSED                            │
└─────────────────────────────────────────────────────┘
```

---

## 💾 Memory & Resource Usage

```
Resource Allocation:

WebDriver Instance
    ├─ Chrome Process: ~100-150 MB
    ├─ Chromedriver: ~50-100 MB
    └─ Total: ~150-250 MB

WebDriverWait
    ├─ Polling Interval: 500ms
    ├─ Max Wait: 15 seconds
    └─ Memory: ~1-2 MB

Test Execution
    ├─ JVM Heap: ~512 MB (default)
    ├─ Test Threads: 1
    └─ Memory: Dynamic allocation

Total Estimated: ~400-500 MB RAM
```

---

**End of Visual Flow Guide**

For detailed information, refer to other documentation files.

