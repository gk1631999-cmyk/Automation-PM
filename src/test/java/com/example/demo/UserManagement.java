package com.example.demo;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class UserManagement {

    static String URL = "https://stg.superadmin.wealthmax.co.uk/";

    static String EMAIL = "admin@wealthmax.local";
    static String PASSWORD = "Admin@12345!";
    static String OTP = "123456";

    private static final By CREATE_USER_BUTTON = By.xpath("//button[contains(normalize-space(),'Create User')]");
    private static final By CREATE_MODAL_TITLE = By.xpath("//*[self::h1 or self::h2 or self::h3][contains(normalize-space(),'Create New User')]");
    private static final By CREATE_MODAL_OVERLAY = By.xpath("//div[contains(@class,'fixed') and contains(@class,'inset-0') and contains(@class,'z-50')]");
    private static final By FIRST_NAME_INPUT = By.xpath("//input[@placeholder='e.g. Steve']");
    private static final By LAST_NAME_INPUT = By.xpath("//input[@placeholder='e.g. Smith']");
    private static final By EMAIL_INPUT = By.xpath("//input[contains(@placeholder,'company.com')]");
    private static final By MOBILE_INPUT = By.xpath("//input[contains(@placeholder,'mobile')]");
    private static final By CANCEL_BUTTON = By.xpath("//button[normalize-space()='Cancel']");
    private static final By[] CREATE_BUTTONS = {
            By.xpath("//button[normalize-space()='Create']"),
            By.xpath("//button[normalize-space()='Submit']"),
            By.xpath("//button[contains(normalize-space(),'Create') or contains(normalize-space(),'Submit')]")
    };

    private static final By ROLE_DROPDOWN_TRIGGER = By.xpath(
            "//app-select//*[normalize-space()='Select Role' or contains(normalize-space(), 'Select Role')]"
    );

    private static class UserSeed {
        final String firstName;
        final String lastName;
        final String role;

        UserSeed(String firstName, String lastName, String role) {
            this.firstName = firstName;
            this.lastName = lastName;
            this.role = role;
        }
    }

    private static By roleOptionByText(String roleName) {
        return By.xpath("//li[normalize-space()='" + roleName + "'] | //div[@role='option' and normalize-space()='" + roleName + "']");
    }

    private static boolean isVisible(WebDriver driver, By locator) {
        List<WebElement> elements = driver.findElements(locator);
        return !elements.isEmpty() && elements.get(0).isDisplayed();
    }

    private static void clickWithFallback(WebDriver driver, WebElement element) {
        try {
            element.click();
        } catch (Exception ignored) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
        }
    }

    private static WebElement waitForFirstClickable(WebDriverWait wait, By... locators) {
        for (By locator : locators) {
            try {
                return wait.until(ExpectedConditions.elementToBeClickable(locator));
            } catch (Exception ignored) {
            }
        }
        throw new RuntimeException("Create/Submit button not clickable using configured locators.");
    }

    private static void selectRole(WebDriver driver, WebDriverWait wait, String roleName) {
        WebElement roleDropdown = wait.until(ExpectedConditions.visibilityOfElementLocated(ROLE_DROPDOWN_TRIGGER));
        wait.until(ExpectedConditions.elementToBeClickable(roleDropdown));
        clickWithFallback(driver, roleDropdown);

        WebElement roleOption = wait.until(ExpectedConditions.visibilityOfElementLocated(roleOptionByText(roleName)));
        wait.until(ExpectedConditions.elementToBeClickable(roleOption));
        clickWithFallback(driver, roleOption);

        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.xpath("//app-select//*[normalize-space()='Select Role']")));
    }

    private static String buildUniqueEmail() {
        return "testuser" + System.currentTimeMillis() + "@wealthmax.local";
    }

    private static String buildUniqueMobile(int index) {
        long suffix = (System.currentTimeMillis() + index) % 10_000_000L;
        return "44777" + String.format("%07d", suffix);
    }

    private static List<UserSeed> usersToCreate() {
        return Arrays.asList(
                new UserSeed("Test", "Support", "Support Manager"),
                new UserSeed("Test", "Onboarding", "Onboarding"),
                new UserSeed("Test", "General", "General Manager")
        );
    }

    private static void waitForUserCreateSuccess(WebDriver driver, String createdEmail) {
        WebDriverWait successWait = new WebDriverWait(driver, Duration.ofSeconds(15));
        successWait.until(ExpectedConditions.or(
                ExpectedConditions.invisibilityOfElementLocated(FIRST_NAME_INPUT),
                ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[contains(translate(normalize-space(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'),'success') or contains(normalize-space(),'User created') or contains(normalize-space(),'created successfully') ]")),
                ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[contains(normalize-space(), '" + createdEmail + "')]"))
        ));
    }

    private static void clickCreateButton(WebDriver driver, WebDriverWait wait) {
        WebElement createButton = waitForFirstClickable(wait, CREATE_BUTTONS);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", createButton);
        wait.until(d -> createButton.isEnabled() && !"true".equalsIgnoreCase(createButton.getDomAttribute("disabled")));
        clickWithFallback(driver, createButton);
    }

    private static void openCreateUserModal(WebDriverWait wait) {
        WebDriver driver = wait.until(d -> d);

        if (isVisible(driver, FIRST_NAME_INPUT)) {
            return;
        }

        WebElement createUserButton = wait.until(ExpectedConditions.elementToBeClickable(CREATE_USER_BUTTON));
        clickWithFallback(driver, createUserButton);

        wait.until(ExpectedConditions.or(
                ExpectedConditions.visibilityOfElementLocated(FIRST_NAME_INPUT),
                ExpectedConditions.visibilityOfElementLocated(CREATE_MODAL_TITLE)
        ));
    }

    private static void closeCreateUserModalIfOpen(WebDriver driver, WebDriverWait wait) {
        if (!isVisible(driver, FIRST_NAME_INPUT) && !isVisible(driver, CREATE_MODAL_TITLE)) {
            return;
        }

        List<WebElement> cancelButtons = driver.findElements(CANCEL_BUTTON);
        if (!cancelButtons.isEmpty() && cancelButtons.get(0).isDisplayed()) {
            clickWithFallback(driver, cancelButtons.get(0));
        }

        wait.until(ExpectedConditions.invisibilityOfElementLocated(FIRST_NAME_INPUT));
        wait.until(ExpectedConditions.invisibilityOfElementLocated(CREATE_MODAL_OVERLAY));
    }

    private static void createSingleUser(WebDriver driver, WebDriverWait wait, UserSeed userSeed, int index) {
        openCreateUserModal(wait);

        String createdEmail = buildUniqueEmail();
        String createdMobile = buildUniqueMobile(index);

        wait.until(ExpectedConditions.visibilityOfElementLocated(FIRST_NAME_INPUT)).sendKeys(userSeed.firstName);

        driver.findElement(LAST_NAME_INPUT).sendKeys(userSeed.lastName);

        driver.findElement(EMAIL_INPUT).sendKeys(createdEmail);

        driver.findElement(MOBILE_INPUT).sendKeys(createdMobile);

        selectRole(driver, wait, userSeed.role);
        clickCreateButton(driver, wait);
        waitForUserCreateSuccess(driver, createdEmail);

        System.out.println("User created successfully: " + createdEmail + " | role: " + userSeed.role);
    }

    public static void main(String[] args) {

        ChromeOptions options = new ChromeOptions();

        // Keep browser open
        options.setExperimentalOption("detach", true);

        WebDriver driver = new ChromeDriver(options);

        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(20));

        try {

            driver.manage().window().maximize();

            // ---------------- LOGIN ----------------

            driver.get(URL);

            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//input[@type='email']")
            )).sendKeys(EMAIL);

            driver.findElement(
                    By.xpath("//input[@type='password']")
            ).sendKeys(PASSWORD);

            driver.findElement(
                    By.xpath("//button[contains(text(),'Login')]")
            ).click();

            // ---------------- OTP ----------------

            wait.until(ExpectedConditions.urlContains("verify-2fa"));

            WebElement otpBox = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.xpath("(//input[@maxlength='1'])[1]")
                    )
            );

            otpBox.sendKeys(OTP);

            driver.findElement(
                    By.xpath("//button[contains(text(),'Verify')]")
            ).click();

            // ---------------- DASHBOARD ----------------

            wait.until(ExpectedConditions.urlContains("dashboard"));

            // ---------------- USER MANAGEMENT ----------------

            wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//span[contains(text(),'User Management')]")
            )).click();

            // ---------------- CREATE MULTIPLE USERS ----------------
            List<UserSeed> userSeeds = usersToCreate();
            List<String> failedUsers = new ArrayList<>();

            for (int i = 0; i < userSeeds.size(); i++) {
                UserSeed userSeed = userSeeds.get(i);
                try {
                    createSingleUser(driver, wait, userSeed, i);
                } catch (Exception createError) {
                    String failure = userSeed.firstName + " " + userSeed.lastName + " (" + userSeed.role + ")";
                    failedUsers.add(failure);
                    System.err.println("Failed to create user: " + failure + " | " + createError.getMessage());
                } finally {
                    closeCreateUserModalIfOpen(driver, wait);
                }
            }

            if (!failedUsers.isEmpty()) {
                throw new RuntimeException("Some users were not created: " + failedUsers);
            }

            System.out.println("All users created successfully in one run.");
            System.out.println("Browser remains open.");

        }

        catch(Exception e) {
            System.err.println("User creation flow failed: " + e.getMessage());
            throw new RuntimeException("Automation failed while creating user.", e);
        }

    }

}