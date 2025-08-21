package tests;

import base.BaseClass1;
import base.BaseClass1;
import org.testng.annotations.*;
import org.openqa.selenium.By;
import org.testng.Assert;
import utils.DataProviders;

public class SearchTest extends BaseClass1 {

    @Parameters("browser")
    @BeforeTest
    public void setUp(String browser) {
        openBrowser(browser);
        driver.get("https://www.amazon.in/");
    }

    @Test(dataProvider = "searchData", dataProviderClass = DataProviders.class)
    public void searchProduct(String product) {
        driver.findElement(By.id("twotabsearchtextbox")).clear();
        driver.findElement(By.id("twotabsearchtextbox")).sendKeys(product);
        driver.findElement(By.id("nav-search-submit-button")).click();

        Assert.assertTrue(driver.getTitle().toLowerCase().contains(product.toLowerCase()),
                "Search results not matching for: " + product);
    }

    @AfterTest
    public void tearDown() {
        closeBrowser();
    }
}
