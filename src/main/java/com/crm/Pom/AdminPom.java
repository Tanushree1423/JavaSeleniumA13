package com.crm.Pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AdminPom {

    @FindBy(xpath = "//button[contains(@class,'oxd-button--secondary')]")
    private WebElement add_plus;

    @FindBy(xpath = "(//div[@class='oxd-select-wrapper'])[1]")
    private WebElement userRole;

    @FindBy(xpath = "(//div[@class='oxd-select-wrapper'])[2]")
    private WebElement status;

    @FindBy(name = "password")
    private WebElement password;

    @FindBy(xpath = "//input[@placeholder='Type for hints...']")
    private WebElement employee_name;

    @FindBy(xpath = "(//input[@class='oxd-input oxd-input--active'])[2]")
    private WebElement username;

    @FindBy(name = "confirmPassword")
    private WebElement confirm_password;

    @FindBy(xpath = "//button[@type='submit']")
    private WebElement save;

    public AdminPom(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }

    public WebElement add_plus() { return add_plus; }
    public WebElement userRole() { return userRole; }
    public WebElement status() { return status; }
    public WebElement password() { return password; }
    public WebElement employeeName() { return employee_name; }
    public WebElement username() { return username; }
    public WebElement confirmPassword() { return confirm_password; }
    public WebElement save() { return save; }
}

