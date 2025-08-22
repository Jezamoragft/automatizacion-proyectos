package org.example;

import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Hello world!
 *
 */
public class App
{
    private WebDriver driver;

    @Before
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    @Test
    public void openUtest() throws InterruptedException {
        driver.get("https://www.utest.com/");
        driver.findElement(By.cssSelector(".unauthenticated-nav-bar__sign-up")).click();
        driver.findElement(By.id("onetrust-accept-btn-handler")).click();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));


    }

    @Test
    public void openGoogle() throws InterruptedException {
        driver.get("https://www.google.com");
        driver.findElement(By.name("q")).sendKeys("GFT");
        driver.findElement(By.name("q")).sendKeys(Keys.ENTER);
        Thread.sleep(3000);
        Assert.assertTrue(driver.findElement(By.xpath("//h3[contains(text(),'GFT Technologies')]")).isDisplayed());

    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
