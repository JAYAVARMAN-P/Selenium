package RevisionDay24;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.time.Duration;

public class DataProviderDemo {
    WebDriver driver;
    @BeforeClass
    void launchBrowser(){
        driver=new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }
    @Test(dataProvider = "dp")
    void login(String email,String password) throws InterruptedException {
        driver.get("https://tutorialsninja.com/demo/index.php?route=account/login");
        driver.manage().window().maximize();
        driver.findElement(By.xpath("//input[@placeholder='E-Mail Address']")).sendKeys(email);
        driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys(password);
        driver.findElement(By.xpath("//input[@class='btn btn-primary']")).click();
        Thread.sleep(2000);
        boolean status=driver.findElement(By.xpath("//h2[contains(text(),'My Account')]")).isDisplayed();
        if(status==true){
            Assert.assertTrue(true);
        }else{
            Assert.fail();
        }
    }
    @AfterClass
    void logout(){
        driver.quit();
    }

    @DataProvider(name="dp",indices = {0,3})
    public Object[][] loginCredentials(){
        Object[][] data=new Object[][]{
                {"abc@gmail.com","12345"},
                {"xyz@gmail.com","1234"},
                {"hello@gmail.com","67890"},
                {"jayavarmanoff@gmail.com","Varma@123"}
        };
        return data;
    }
}
