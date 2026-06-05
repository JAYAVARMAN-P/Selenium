package RevisionSecondTime26;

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
    public void launch(){
        driver=new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        driver.manage().window().maximize();
    }

    @Test(priority=1)
    public void login(){
        //PageObjectModel pg=new PageObjectModel(driver);
        PageObjectModel2 pg=new PageObjectModel2(driver);
        pg.setUsername("Admin");
        pg.setPassword("admin123");
        pg.setLoginButton();

        Assert.assertEquals(driver.getTitle(),"OrangeHRM");
    }
    @AfterClass
    public void close(){
        driver.quit();
    }
}
