package tests;

import base.BaseClass;
import base.BaseClass1;
import org.testng.annotations.*;
import org.openqa.selenium.By;
import org.testng.Assert;

public class CartTest extends BaseClass1 {

    @Parameters("browser")
    @BeforeTest
    public void setUp(String browser) {
        openBrowser(browser);
        driver.get("https://www.amazon.in/");
    }

    @Test(priority = 1)
    public void addToCartTest() {
        driver.findElement(By.id("twotabsearchtextbox")).sendKeys("laptop");
        driver.findElement(By.id("nav-search-submit-button")).click();

        driver.findElement(By.cssSelector("div.s-main-slot div[data-component-type='s-search-result']")).click();

        for (String winHandle : driver.getWindowHandles()) {
            driver.switchTo().window(winHandle);
        }

        driver.findElement(By.id("add-to-cart-button")).click();

        driver.findElement(By.id("nav-cart")).click();
        Assert.assertTrue(driver.getPageSource().contains("laptop"), "Product not added to cart!");
    }

    @Test(priority = 2, dependsOnMethods = "addToCartTest")
    public void removeFromCartTest() {
        driver.findElement(By.name("submit.delete.Cf1b2f4e3-xxxx-xxxx-xxxx")).click(); // dynamic id example
        Assert.assertTrue(driver.getPageSource().contains("empty"), "Cart not empty after removal!");
    }

    @AfterTest
    public void tearDown() {
        closeBrowser();
    }
}
