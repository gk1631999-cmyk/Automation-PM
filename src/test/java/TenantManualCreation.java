package com.example.demo;

import java.time.Duration;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.*;

public class TenantManualCreation {

    private static final String URL = "https://stg.superadmin.wealthmax.co.uk/";
    private static final String EMAIL = "admin@wealthmax.local";
    private static final String PASSWORD = "Admin@12345!";
    private static final String OTP = "123456";

    private static final By CREATE_TENANT_BUTTON = By.xpath("//button[contains(.,'Create Tenant')]");
    private static final By CONTINUE_MANUAL = By.xpath("//button[contains(.,'Continue with Manual')]");
    private static final By SAVE_AND_NEXT = By.xpath("//button[contains(.,'Save & Next')]");
    private static final By ONBOARD_MODAL = By.xpath("//*[contains(text(),'Choose your onboarding method')]");
    private static final By MANUAL_OPTION = By.xpath("//*[contains(text(),'Manual Creation')]");

    private static final By COMPANY_NAME = By.xpath("//input[@placeholder='Enter company name']");
    private static final By TRADING_STYLE = By.xpath("//input[contains(@placeholder,'Ltd')]");
    private static final By COMPANY_NUMBER = By.xpath("//input[contains(@placeholder,'12345678')]");
    private static final By FRN = By.xpath("//input[contains(@placeholder,'123456')]");
    private static final By WEBSITE = By.xpath("//input[contains(@placeholder,'https://')]");

    private static final By MOBILE = By.xpath("//input[@type='tel']");
    private static final By TELEPHONE = By.xpath("//input[contains(@placeholder,'1234567890')]");
    private static final By EMAIL_FIELD = By.xpath("//input[contains(@placeholder,'info@company.com')]");
    private static final By COMPLIANCE_EMAIL = By.xpath("//input[contains(@placeholder,'compliance')]");

    private static final By POSTCODE = By.xpath("//input[contains(@placeholder,'Postcode')]");
    private static final By ADDRESS = By.xpath("//input[contains(@placeholder,'Address')]");
    private static final By CITY = By.xpath("//input[contains(@placeholder,'City')]");
    private static final By COUNTRY = By.xpath("//div[contains(text(),'United Kingdom')]");

    private static WebDriver driver;
    private static WebDriverWait wait;

    public static void main(String[] args) {

        ChromeOptions options = new ChromeOptions();
        options.setExperimentalOption("detach", true);

        driver = new ChromeDriver(options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        try {
            driver.manage().window().maximize();

            login();
            openTenantPage();
            createManualTenant();

            System.out.println("✅ Manual Tenant Created Successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ================= LOGIN =================
    private static void login() {
        driver.get(URL);

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@type='email']"))).sendKeys(EMAIL);
        driver.findElement(By.xpath("//input[@type='password']")).sendKeys(PASSWORD);
        driver.findElement(By.xpath("//button[contains(text(),'Login')]")).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//input[@maxlength='1'])[1]"))).sendKeys(OTP);
        driver.findElement(By.xpath("//button[contains(text(),'Verify')]")).click();

        wait.until(ExpectedConditions.urlContains("dashboard"));
    }

    // ================= NAVIGATION =================
    private static void openTenantPage() {
        WebElement menu = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//span[contains(text(),'Tenant Management')]")));
        menu.click();
        wait.until(ExpectedConditions.urlContains("tenant"));
    }

    // ================= CREATE MANUAL =================
    private static void createManualTenant() {

        click(CREATE_TENANT_BUTTON);

        wait.until(ExpectedConditions.visibilityOfElementLocated(ONBOARD_MODAL));

        click(MANUAL_OPTION);
        click(CONTINUE_MANUAL);

        fillCompanyInfo();
        fillContactInfo();
        fillAddressInfo();

        click(SAVE_AND_NEXT);
    }

    // ================= SECTION 1 =================
    private static void fillCompanyInfo() {
        type(COMPANY_NAME, "Test Company " + System.currentTimeMillis());
        type(TRADING_STYLE, "Ltd");
        type(COMPANY_NUMBER, "12345678");
        type(FRN, "654321");
        type(WEBSITE, "https://test.com");
    }

    // ================= SECTION 2 =================
    private static void fillContactInfo() {
        type(MOBILE, "9876543210");
        type(TELEPHONE, "02012345678");
        type(EMAIL_FIELD, "test@mail.com");
        type(COMPLIANCE_EMAIL, "compliance@mail.com");
    }

    // ================= SECTION 3 =================
    private static void fillAddressInfo() {
        type(POSTCODE, "SW1A 1AA");
        type(ADDRESS, "London Street");
        type(CITY, "London");

        try {
            click(COUNTRY);
        } catch (Exception ignored) {}
    }

    // ================= COMMON METHODS =================
    private static void click(By locator) {
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
        scroll(element);

        try {
            element.click();
        } catch (Exception e) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
        }
    }

    private static void type(By locator, String text) {
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        scroll(element);
        element.clear();
        element.sendKeys(text);
    }

    private static void scroll(WebElement element) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
    }
}