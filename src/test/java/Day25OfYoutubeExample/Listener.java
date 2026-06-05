package Day25OfYoutubeExample;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;
//@Listener(MyListeners.class)
public class Listener {
    WebDriver driver;
    @BeforeClass
    void setup() throws InterruptedException {
        driver=new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        driver.manage().window().maximize();
        Thread.sleep(3000);
    }
    @Test(priority = 1)
    void testlogo(){
        boolean logo=driver.findElement(By.xpath("//img[@alt='company-branding']")).isDisplayed();
        Assert.assertEquals(logo,true);
    }
    @Test(priority = 2)
    void testAppUrl(){
        Assert.assertEquals(driver.getCurrentUrl(),"https://opensource-demo.orangehrmlive.com/web/index.php/");
    }
    @Test(priority = 3,dependsOnMethods = {"testAppUrl"})
    void testHomeTitle(){
        Assert.assertEquals(driver.getTitle(),"OrangeHRM");
    }
    @AfterClass
    void quit(){
        driver.quit();
    }


}
