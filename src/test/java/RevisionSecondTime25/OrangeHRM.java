package RevisionSecondTime25;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;

public class OrangeHRM {
    WebDriver driver;
    @BeforeClass
    public void launch(){
        driver=new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        driver.manage().window().maximize();
    }
    @Test(priority = 1)
    public void getLogo(){
        boolean logo=driver.findElement(By.xpath("//img[@alt='company-branding']")).isDisplayed();
       Assert.assertTrue(logo);
    }
    @Test(priority = 2)
    public void getUrl(){
        Assert.assertEquals(driver.getCurrentUrl(),"https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
    }
    @Test(priority = 3,dependsOnMethods = {"getUrl"})
    public void checkTitle(){
        Assert.assertEquals(driver.getTitle(),"OrangeHRM");
    }
    @AfterClass
    public void closeBrowser(){
        driver.quit();
    }
}
