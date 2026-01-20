package com.crm.BaseClass;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import com.crm.FileUtility.ReadFromProperty;

public class HomePageBase {

    protected WebDriver driver;

    @BeforeClass
    public void precondition() throws IOException {

        String browser = ReadFromProperty.readProperty("browser");
        String url = ReadFromProperty.readProperty("url");

        if (browser.equalsIgnoreCase("chrome")) {
            driver = new ChromeDriver();
        }

        driver.manage().window().maximize();
        driver.get(url);
    }

    @AfterClass
    public void postCondition() {
        if (driver != null) {
            driver.quit();
        }
    }
}






       
