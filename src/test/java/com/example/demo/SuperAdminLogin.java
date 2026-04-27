package com.example.demo;

import java.time.Duration;
import java.util.Scanner;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SuperAdminLogin {

    static String URL = "https://stg.superadmin.wealthmax.co.uk/login";

    static String EMAIL = "admin@wealthmax.local";
    static String PASSWORD = "Admin@12345!";
    static String OTP = "123456";

    public static void main(String[] args) {

        ChromeOptions options = new ChromeOptions();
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

            // ---------------- OTP PAGE ----------------

            wait.until(ExpectedConditions.urlContains("verify-2fa"));

            WebElement firstOtpBox = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.xpath("(//input[@maxlength='1'])[1]")
                    )
            );

            firstOtpBox.click();

            // Enter OTP
            firstOtpBox.sendKeys(OTP);

            // Click Verify
            WebElement verifyButton = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.xpath("//button[contains(text(),'Verify')]")
                    )
            );

            verifyButton.click();

            // ---------------- DASHBOARD ----------------

            wait.until(ExpectedConditions.or(
                    ExpectedConditions.urlContains("dashboard"),
                    ExpectedConditions.urlContains("super-admin/dashboard")
            ));

            System.out.println("Login successful.");
            System.out.println("Browser will stay open.");
            System.out.println("Press Enter to close browser...");

            // Keeps browser open until you press Enter
            new Scanner(System.in).nextLine();

        }
        catch (Exception e) {

            e.printStackTrace();

        }


    }

}