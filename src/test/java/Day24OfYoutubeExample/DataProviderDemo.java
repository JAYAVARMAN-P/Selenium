package Day24OfYoutubeExample;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviderDemo {
    WebDriver driver;
    @BeforeClass
    void setUp(){
        driver=new ChromeDriver();
    }

    @Test(dataProvider = "dp")
    void testLogin(String email,String password) throws InterruptedException {
        driver.get("https://tutorialsninja.com/demo/index.php?route=account/login");
        driver.manage().window().maximize();
        driver.findElement(By.xpath("//input[@id='input-email']")).sendKeys(email);
        driver.findElement(By.xpath("//input[@id='input-password']")).sendKeys(password);
        driver.findElement(By.xpath("//input[@class='btn btn-primary']")).click();
        Thread.sleep(2000);
        boolean status=driver.findElement(By.xpath("//h2[text()='My Account']")).isDisplayed();
        if(status==true){
            driver.findElement(By.xpath("//a[text()='Logout'][@class='list-group-item']")).click();
            Assert.assertTrue(true);
        }else{
            Assert.fail();
        }

    }

    @AfterClass
    void logout(){
       // driver.close();
    }
    @DataProvider(name = "dp",indices = {0,2,3})
    public Object[][] login() {
        Object[][] data = new Object[][] {
                {"abc@gmail.com", "12345"},
                {"xyz@gmail.com", "xcvbnm"},
                {"ujfhiuhri@gmail.com", "fghj"},
                {"jayavarmanoff@gmail.com","Varma@123"}
        };
        return data;
    }



}

