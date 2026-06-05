package Day26OfYoutubeExample;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;

public class LoginTest {
    WebDriver driver;
    @BeforeClass
    public void setLogin(){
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
    }

    @AfterClass
    public void closePage(){

    }
}
