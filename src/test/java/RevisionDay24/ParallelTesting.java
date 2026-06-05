package RevisionDay24;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import java.time.Duration;

public class ParallelTesting {
    WebDriver driver;
    @BeforeClass
    @Parameters({"browser","url"})
    public void setUp(String br,String url){
        switch(br.toLowerCase()){
            case "chrome":driver=new ChromeDriver();break;
            case "edge":driver=new EdgeDriver();break;
            default:System.out.println("Invalid browser");
        }
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
        driver.get(url);
        driver.manage().window().maximize();
    }
    @Test(priority=1)
    public void login(){
        driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys("Admin");
        driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys("admin123");
        driver.findElement(By.xpath("//button[@type='submit']")).click();
    }
    @Test(priority = 2)
    public void logo(){
        boolean logoIsDisplayed=driver.findElement(By.xpath("//div[@class='oxd-brand-banner']//img")).isDisplayed();
        Assert.assertEquals(logoIsDisplayed,true);
    }
    @Test(priority = 3)
    public void getTitle(){
        Assert.assertEquals(driver.getTitle(),"OrangeHRM");
    }
    @Test(priority = 4)
    public void getURL(){
        Assert.assertEquals(driver.getCurrentUrl(),"https://opensource-demo.orangehrmlive.com/web/index.php/dashboard/index");
    }

}
