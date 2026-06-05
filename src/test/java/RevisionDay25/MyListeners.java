package RevisionDay25;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;

public class MyListeners {
    WebDriver driver;
    @BeforeClass
    public void launch(){
        driver=new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        driver.manage().window().maximize();
    }
    @Test(priority = 1)
    public void testLogo(){
        boolean logoStatus=driver.findElement(By.xpath("//div[@class='orangehrm-login-branding']")).isDisplayed();
        Assert.assertEquals(logoStatus,true);
    }
    @Test(priority = 3,dependsOnMethods={"getURL"})
    public void getTitle(){
        Assert.assertEquals(driver.getTitle(),"OrangeHRM");
    }
    @Test(priority = 2)
    public void getURL(){
        Assert.assertEquals(driver.getCurrentUrl(),"https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
    }
    @AfterClass
    public void closeBrowser(){
        driver.quit();
    }

}
