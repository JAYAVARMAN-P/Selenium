package RevisionDay23;

import org.apache.commons.collections4.bidimap.DualHashBidiMap;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class DependencyMethods {

    WebDriver driver;
    WebDriverWait wait;
    @Test(priority = 1,groups={"sanity"})
    public void setUp(){
        driver=new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        driver.manage().window().maximize();
        Assert.assertTrue(true);
    }
    @Test(priority = 2,dependsOnMethods={"setUp"},groups={"regression"})
    public void login(){
        wait=new WebDriverWait(driver,Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@placeholder='Username']"))).sendKeys("Admin");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@placeholder='Password']"))).sendKeys("admin123");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[@type='submit']"))).click();
        Assert.assertTrue(true);

    }
    @Test(priority=3,dependsOnMethods = {"login"},groups={"sanity,regression"})
    public void search(){
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@placeholder='Search']"))).sendKeys("Time");
        Assert.assertTrue(true);
    }
    @Test(priority = 4,dependsOnMethods = {"login"},groups={"functional"})
    public void logout(){
        driver.quit();
        Assert.assertTrue(true);
    }
}
