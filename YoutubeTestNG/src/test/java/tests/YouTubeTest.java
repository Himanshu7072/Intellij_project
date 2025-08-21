package tests;

import org.openqa.selenium.By;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import base.BaseClass;

public class YouTubeTest extends BaseClass {

    @Parameters("browser")
    @BeforeTest
    public void setUp(String browser) {
        openBrowser(browser);
    }

    @Test
    public void searchYouTube() {
        driver.get("https://www.youtube.com/");
        driver.findElement(By.name("search_query")).sendKeys("TestNG tutorial");
        driver.findElement(By.id("search-icon-legacy")).click();
    }

    @AfterTest
    public void tearDown() {
        closeBrowser();
    }
}
