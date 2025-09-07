package TestPackage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;

public class LoginLogoutTestNG {
    WebDriver driver;
    WebDriverWait wait;

    @BeforeClass
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.get("https://the-internet.herokuapp.com/login");
    }

    @Test(priority = 1)
    public void testLogin() {
        WebElement username = driver.findElement(By.id("username"));
        WebElement password = driver.findElement(By.id("password"));
        WebElement loginBtn = driver.findElement(By.cssSelector("button[type='submit']"));

        username.clear();
        username.sendKeys("tomsmith");
        password.clear();
        password.sendKeys("SuperSecretPassword!");
        loginBtn.click();

        WebElement message = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("flash")));
        String msgText = message.getText();
        System.out.println("Login Message: " + msgText);
        Assert.assertTrue(msgText.contains("You logged into a secure area!"), "Login failed!");
    }

    @Test(priority = 2)
    public void testLogout() {
        WebElement logoutBtn = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("a[href='/logout']")));
        logoutBtn.click();

        WebElement message = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("flash")));
        String msgText = message.getText();
        System.out.println("Logout Message: " + msgText);
        Assert.assertTrue(msgText.contains("You logged out of the secure area!"), "Logout failed!");
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
