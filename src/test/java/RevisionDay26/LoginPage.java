package RevisionDay26;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;

public class LoginPage {
    WebDriver driver;
    @BeforeClass
    public void login(){
        driver=new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        driver.manage().window().maximize();
    }
    @Test
    public void testLogin(){
        PageObjectModelDemo2 demo=new PageObjectModelDemo2(driver);
        demo.setUsername("Admin");
        demo.setPassword("admin123");
        demo.setLoginButton();
        Assert.assertEquals(driver.getTitle(),"OrangeHRM");
    }
    @AfterClass
    public void close(){
        driver.quit();
    }
}
