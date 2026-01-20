package LoginModule;

import java.time.Duration;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.crm.BaseClass.HomePageBase;
import com.crm.FileUtility.ReadFromExcel;
import com.crm.Pom.Login;

public class LoginTest extends HomePageBase {

    // Open login page before every test
    @BeforeMethod
    public void openLoginPage() {
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
    }

    @Test
    public void tc_Login_001() {
        Login login = new Login(driver);
        Assert.assertTrue(login.username().isDisplayed());
    }


    // TC_Login_002 – Username field displayed
    @Test
    public void tc_Login_002() {
        Login login = new Login(driver);
        Assert.assertTrue(login.username().isDisplayed());
    }

    // TC_Login_003 – Password field displayed
    @Test
    public void tc_Login_003() {
        Login login = new Login(driver);
        Assert.assertTrue(login.password().isDisplayed());
    }

    // TC_Login_004 – Login button displayed
    @Test
    public void tc_Login_004() {
        Login login = new Login(driver);
        Assert.assertTrue(login.loginBtn().isDisplayed());
    }

    // TC_Login_005 – Forgot password link displayed
    @Test
    public void tc_Login_005() {
        Login login = new Login(driver);
        Assert.assertTrue(login.forgotPassword().isDisplayed());
    }

    // TC_Login_006 – URL validation
    @Test
    public void tc_Login_006() {
        Assert.assertTrue(driver.getCurrentUrl().contains("login"));
    }

    // TC_Login_007 – Title validation
    @Test
    public void tc_Login_007() {
        Assert.assertTrue(driver.getTitle().contains("OrangeHRM"));
    }

    // TC_Login_008 – Page loads successfully
    @Test
    public void tc_Login_008() {
        Assert.assertTrue(driver.getTitle().contains("OrangeHRM"));
    }

    // TC_Login_009 – Login page URL check
    @Test
    public void tc_Login_009() {
        Assert.assertTrue(driver.getCurrentUrl().contains("auth/login"));
    }

    // TC_Login_010 – Valid login (Excel)
    @Test
    public void tc_Login_010() throws Exception {

    	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    	wait.until(ExpectedConditions.urlContains("dashboard"));
    	Assert.assertTrue(driver.getCurrentUrl().contains("dashboard"));
;
    }

    // TC_Login_011 – Invalid username
    @Test
    public void tc_Login_011() throws Exception {

        Login login = new Login(driver);

        String username = ReadFromExcel.single("Sheet1", 11, 2);
        String password = ReadFromExcel.single("Sheet1", 11, 3);

        login.username().sendKeys(username);
        login.password().sendKeys(password);
        login.loginBtn().click();

        Assert.assertTrue(login.errorMessage().isDisplayed());
    }

    // TC_Login_012 – Invalid password
    @Test
    public void tc_Login_012() throws Exception {

        Login login = new Login(driver);

        String username = ReadFromExcel.single("Sheet1", 12, 2);
        String password = ReadFromExcel.single("Sheet1", 12, 3);

        login.username().sendKeys(username);
        login.password().sendKeys(password);
        login.loginBtn().click();

        Assert.assertTrue(login.errorMessage().isDisplayed());
    }

    // TC_Login_013 – Blank credentials
    @Test
    public void tc_Login_013() {

        Login login = new Login(driver);
        login.loginBtn().click();

        Assert.assertTrue(login.errorMessage().isDisplayed());
    }

    // TC_Login_014 – Blank username
    @Test
    public void tc_Login_014() throws Exception {

        Login login = new Login(driver);

        String password = ReadFromExcel.single("Sheet1", 14, 2);

        login.password().sendKeys(password);
        login.loginBtn().click();

        Assert.assertTrue(login.errorMessage().isDisplayed());
    }

    // TC_Login_015 – Blank password
    @Test
    public void tc_Login_015() throws Exception {

        Login login = new Login(driver);

        String username = ReadFromExcel.single("Sheet1", 15, 2);

        login.username().sendKeys(username);
        login.loginBtn().click();

        Assert.assertTrue(login.errorMessage().isDisplayed());
    }
}





