package com.example.demo;

import java.time.Duration;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.*;

public class TenantManagement {

    static String URL = "https://stg.superadmin.wealthmax.co.uk/";

    static String EMAIL = "admin@wealthmax.local";
    static String PASSWORD = "Admin@12345!";
    static String OTP = "123456";

    static int TOTAL_TENANTS = 2;

    private static final By LICENSED_CREDITS_INPUT = By.xpath("//input[@type='number']");
    private static final By LICENSED_DURATION_INPUT = By.xpath("//input[contains(@placeholder,'months')]");
    private static final By[] LICENSED_TARGETS = {
            By.xpath("//*[normalize-space()='Licensed']/ancestor::div[contains(@class,'cursor-pointer')][1]"),
            By.xpath("//*[normalize-space()='Licensed']/ancestor::label[1]"),
            By.xpath("//*[normalize-space()='Licensed']"),
            By.xpath("//div[contains(@class,'items-center') and .//*[normalize-space()='Licensed']]"),
            By.xpath("/html/body/app-root/app-superadmin-shell/div/div/div/div/main/app-superadmin-tenant-page/app-invite-tenant-popup/app-popup-reusable/div/div/div/div/form/div[2]/div[3]/div/div[1]/div[3]")
    };

    // ---------------- COMMON METHODS ----------------

    private static void clickJS(WebDriver driver, WebElement element) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
    }

    private static WebElement firstVisible(WebDriver driver, By... locators) {
        for (By locator : locators) {
            for (WebElement element : driver.findElements(locator)) {
                if (element.isDisplayed()) {
                    return element;
                }
            }
        }
        throw new NoSuchElementException("No visible element found for provided locators.");
    }

    private static void clickRobust(WebDriver driver, WebDriverWait wait, WebElement element) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", element);
        try {
            wait.until(ExpectedConditions.elementToBeClickable(element));
        } catch (Exception ignored) {
        }

        try {
            element.click();
            return;
        } catch (Exception ignored) {
        }

        try {
            new Actions(driver).moveToElement(element).pause(Duration.ofMillis(120)).click().perform();
            return;
        } catch (Exception ignored) {
        }

        clickJS(driver, element);
    }

    private static boolean isLicensedSelected(WebDriver driver) {
        for (WebElement input : driver.findElements(LICENSED_CREDITS_INPUT)) {
            if (input.isDisplayed()) {
                return true;
            }
        }
        return false;
    }

    private static void selectLicensedPlan(WebDriver driver, WebDriverWait wait) {
        RuntimeException lastError = null;

        for (int attempt = 1; attempt <= 8; attempt++) {
            try {
                WebElement licensed = firstVisible(driver, LICENSED_TARGETS);
                clickRobust(driver, wait, licensed);

                new WebDriverWait(driver, Duration.ofSeconds(2))
                        .until(TenantManagement::isLicensedSelected);
                System.out.println("Licensed selected on attempt: " + attempt);
                return;
            } catch (Exception e) {
                lastError = new RuntimeException("Licensed click attempt failed: " + attempt, e);
            }
        }

        throw new TimeoutException("Licensed plan was not selected after retries.", lastError);
    }

    private static String uniqueEmail() {
        return "tenant" + System.currentTimeMillis() + "@mail.com";
    }

    private static String uniqueCompany() {
        return "TestCompany_" + System.currentTimeMillis();
    }

    private static String uniqueNumber() {
        int num = (int)(Math.random() * 90000000) + 10000000;
        return String.valueOf(num);
    }

    // ---------------- LOGIN ----------------

    private static void login(WebDriver driver, WebDriverWait wait) {

        driver.get(URL);

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//input[@type='email']")
        )).sendKeys(EMAIL);

        driver.findElement(By.xpath("//input[@type='password']")).sendKeys(PASSWORD);

        driver.findElement(By.xpath("//button[contains(text(),'Login')]")).click();

        wait.until(ExpectedConditions.urlContains("verify-2fa"));

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("(//input[@maxlength='1'])[1]")
        )).sendKeys(OTP);

        driver.findElement(By.xpath("//button[contains(text(),'Verify')]")).click();

        wait.until(ExpectedConditions.urlContains("dashboard"));
    }

    // ---------------- NAVIGATION ----------------

    private static void openTenantPage(WebDriver driver, WebDriverWait wait) {

        WebElement menu = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//span[contains(text(),'Tenant Management')]")
        ));
        clickJS(driver, menu);

        wait.until(ExpectedConditions.urlContains("tenant"));
    }

    private static void clickCreateTenant(WebDriver driver, WebDriverWait wait) {

        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[contains(.,'Create Tenant')]")
        ));
        clickJS(driver, btn);
    }

    // ---------------- INVITE FLOW ----------------

    private static void chooseInviteTenant(WebDriver driver, WebDriverWait wait) {

        WebElement invite = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//div[contains(.,'Invite Tenant')]")
        ));
        clickJS(driver, invite);

        WebElement continueBtn = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[contains(.,'Continue')]")
        ));
        clickJS(driver, continueBtn);
    }

    // ---------------- SUBSCRIPTION (🔥 FIXED) ----------------

    private static void selectSubscription(WebDriver driver, WebDriverWait wait, String type) {

        System.out.println("Selecting: " + type);

        // remove focus
        driver.findElement(By.tagName("body")).click();

        if (type.equals("FREE")) {

            WebElement free = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//div[contains(.,'Free Trial')]")
            ));
            clickRobust(driver, wait, free);
        }

        else {
            selectLicensedPlan(driver, wait);
        }
    }

    // ---------------- FORM ----------------

    private static void fillForm(WebDriver driver, WebDriverWait wait, String type) {

        String company = uniqueCompany();
        String email = uniqueEmail();
        String number = uniqueNumber();

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//input[contains(@placeholder,'Advisers')]")
        ));

        driver.findElement(By.xpath("//input[contains(@placeholder,'Advisers')]")).sendKeys(company);
//        driver.findElement(By.xpath("//input[contains(@placeholder,'123')]")).sendKeys(number);

        driver.findElement(By.xpath("//input[contains(@placeholder,'Steve')]")).sendKeys("Test");
        driver.findElement(By.xpath("//input[contains(@placeholder,'Smith')]")).sendKeys("User");

        driver.findElement(By.xpath("//input[@type='tel']")).sendKeys("447" + number);
        driver.findElement(By.xpath("//input[contains(@placeholder,'gmail')]")).sendKeys(email);

        // 🔥 subscription fix
        selectSubscription(driver, wait, type);

        if (type.equals("LICENSED")) {

            WebElement credits = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    LICENSED_CREDITS_INPUT
            ));
            credits.clear();
            credits.sendKeys("50");

            WebElement duration = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    LICENSED_DURATION_INPUT
            ));
            duration.clear();
            duration.sendKeys("12");
        }
    }

    // ---------------- SUBMIT ----------------

    private static void submit(WebDriver driver, WebDriverWait wait) {

        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[contains(.,'Send Invitation')]")
        ));

        clickJS(driver, btn);

        wait.until(ExpectedConditions.invisibilityOfElementLocated(
                By.xpath("//button[contains(.,'Send Invitation')]")
        ));
    }

    // ---------------- MAIN ----------------

    public static void main(String[] args) {

        ChromeOptions options = new ChromeOptions();
        options.setExperimentalOption("detach", true);

        WebDriver driver = new ChromeDriver(options);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(25));

        try {

            driver.manage().window().maximize();

            login(driver, wait);
            openTenantPage(driver, wait);

            for (int i = 1; i <= TOTAL_TENANTS; i++) {

                System.out.println("Creating tenant: " + i);

                clickCreateTenant(driver, wait);
                chooseInviteTenant(driver, wait);

                if (i % 2 == 0) {
                    fillForm(driver, wait, "LICENSED");
                } else {
                    fillForm(driver, wait, "FREE");
                }

                submit(driver, wait);

                new WebDriverWait(driver, Duration.ofSeconds(3)).until(ExpectedConditions.or(
                        ExpectedConditions.invisibilityOfElementLocated(By.xpath("//button[contains(.,'Send Invitation')]")),
                        ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[contains(.,'Create Tenant')]"))
                ));
            }

            System.out.println("All tenants created successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}