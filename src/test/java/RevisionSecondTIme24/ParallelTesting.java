package RevisionSecondTIme24;

import com.beust.jcommander.Parameter;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import java.time.Duration;

public class ParallelTesting {
    WebDriver driver;
    WebDriverWait wait;
    @BeforeClass
    @Parameters({"browser","url"})
    public void setUp(String browser,String url){
        switch(browser.toLowerCase()){
            case "chrome" :driver=new ChromeDriver();break;
            case "edge": driver=new EdgeDriver();break;
            default:System.out.println("Invalid browser"); return;
        }
        driver.get(url);
        driver.manage().window().maximize();
    }

    @Test(priority=1)
    public void testLogo(){
        wait=new WebDriverWait(driver,Duration.ofSeconds(10));
        boolean logo=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//img[@alt='company-branding']"))).isDisplayed();
        Assert.assertEquals(logo,true);
    }

    @Test(priority=2)
    public void testTitle(){
        Assert.assertEquals(driver.getTitle(),"OrangeHRM");
    }

    @AfterClass
    public void closeBrowser(){
        driver.quit();
    }
}
