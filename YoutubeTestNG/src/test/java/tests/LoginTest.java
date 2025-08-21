package tests;

import base.BaseClass1;
import org.testng.annotations.*;
import org.openqa.selenium.By;
import org.testng.Assert;
import utils.DataProviders;

public class LoginTest extends BaseClass1 {

    @Parameters("browser")
    @BeforeTest
    public void setUp(String browser) {
        openBrowser(browser);
        driver.get("https://www.amazon.in/");
    }

    @Test(dataProvider = "loginData", dataProviderClass = DataProviders.class, enabled = false)
    public void loginTest(String email, String password) {
        driver.findElement(By.id("nav-link-accountList")).click();
        driver.findElement(By.id("ap_email")).sendKeys(email);
        driver.findElement(By.id("continue")).click();
        driver.findElement(By.id("ap_password")).sendKeys(password);
        driver.findElement(By.id("signInSubmit")).click();

        Assert.assertTrue(driver.getTitle().contains("Amazon"), "Login failed!");
    }

    @AfterTest
    public void tearDown() {
        closeBrowser();
    }
}
