package com.crm.Pom;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Login {

    private WebDriver driver;
    private WebDriverWait wait;

    private By username = By.xpath("//input[@name='username']");
    private By password = By.xpath("//input[@name='password']");
    private By loginBtn = By.xpath("//button[@type='submit']");
    private By forgotPassword = By.xpath("//p[text()='Forgot your password?']");
    private By errorMsg = By.xpath("//p[contains(@class,'oxd-alert-content-text')]");

    public Login(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public WebElement username() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(username));
    }

    public WebElement password() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(password));
    }

    public WebElement loginBtn() {
        return wait.until(ExpectedConditions.elementToBeClickable(loginBtn));
    }

    public WebElement forgotPassword() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(forgotPassword));
    }

    public WebElement errorMessage() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(errorMsg));
    }
}





