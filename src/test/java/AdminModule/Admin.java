package AdminModule;

import java.time.Duration;

import org.openqa.selenium.Keys;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import com.crm.BaseClass.HomePageBase;
import com.crm.FileUtility.ReadFromExcel;
import com.crm.javaUtility.GenerateDynamicData;
import com.crm.Pom.AdminPom;
import com.crm.Pom.HomePage;

public class Admin extends HomePageBase {

    @Test
    public void tc_0020() throws Exception {

        HomePage home = new HomePage(driver);
        home.admin().click();

        AdminPom admin = new AdminPom(driver);
        admin.add_plus().click();

        Actions act = new Actions(driver);

        act.click(admin.userRole())
           .sendKeys(Keys.ARROW_DOWN)
           .sendKeys(Keys.ENTER)
           .perform();

        act.click(admin.status())
           .sendKeys(Keys.ARROW_DOWN)
           .sendKeys(Keys.ENTER)
           .perform();

        String empName = ReadFromExcel.single("Sheet1", 1, 3);
        admin.employeeName().sendKeys(empName);

        Thread.sleep(2000);
        act.sendKeys(Keys.ARROW_DOWN).sendKeys(Keys.ENTER).perform();

        String username =
                GenerateDynamicData.dynamicName(
                        ReadFromExcel.single("Sheet1", 1, 4));
        admin.username().sendKeys(username);

        String password = ReadFromExcel.single("Sheet1", 1, 2);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(admin.password()));

        admin.password().sendKeys(password);
        admin.confirmPassword().sendKeys(password);

        admin.save().click();
    }
}



