package RevisionSecondTIme24;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.time.Duration;

public class DataProvidersdemo {
    WebDriver driver;
    @BeforeClass
    public void launchBrowser(){
        driver=new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }
    @Test(dataProvider="dp")
    public void login(String email,String password){
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        driver.manage().window().maximize();
        driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys(email);
        driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys(password);
        driver.findElement(By.xpath("//button[@type='submit']")).click();
    }
    @AfterClass
    public void closeBrowser(){
        driver.quit();
    }

    @DataProvider(name = "dp")
    public Object[][] loginCredential(){
        Object[][] credentials=new Object[][]{
                {"abc@gmail.com","12345"},
                {"xyz@gmail.com","087656"},
                {"jayavarmanoff@gmail.com","Varma Varma"},
                {"Admin","admin123"}
        };
        return credentials;
    }
}
