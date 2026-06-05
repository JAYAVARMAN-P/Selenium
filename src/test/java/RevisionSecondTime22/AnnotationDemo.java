package RevisionSecondTime22;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.v147.emulation.model.ScreenOrientationLockChanged;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.*;
import org.testng.internal.invokers.ExpectedExceptionsHolder;

import java.time.Duration;

public class AnnotationDemo extends BaseTest{
    WebDriver driver;
    WebDriverWait wait;

    @BeforeClass
    public void launch(){
        driver=new ChromeDriver();
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        driver.manage().window().maximize();
        System.out.println("Launched successfully using Before class method");
    }
    @BeforeMethod
    public void login(){
        wait=new WebDriverWait(driver,Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@placeholder='Username']"))).sendKeys("Admin");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@placeholder='Password']"))).sendKeys("admin123");
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@type='submit']"))).click();
        System.out.println("Login is Before Method");
    }
    @Test(priority=1)
    public void search(){

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@placeholder='Search']"))).sendKeys("Leave");
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@class='oxd-icon-button oxd-main-menu-button']"))).click();
        System.out.println("Test1 executed successfully");
    }
    @Test(priority=2)
    public void secondSearch(){
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@placeholder='Search']"))).sendKeys("PIM");
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@class='oxd-icon-button oxd-main-menu-button']"))).click();
        System.out.println("Test2 executed successfully");
    }
    @AfterMethod
    public void logout(){
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//img[@class='oxd-userdropdown-img']"))).click();
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(text(),'Logout')]"))).click();
        System.out.println("Logout using after method");
    }
    @AfterClass
    public void quit(){
        driver.quit();
        System.out.println("After class...");
    }




}
