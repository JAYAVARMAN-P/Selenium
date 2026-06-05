package RevisionSecondTime18;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.File;
import java.time.Duration;

public class Screenshots {
    public static void main(String[] args) {
        WebDriver driver=new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://testautomationpractice.blogspot.com/");
        driver.manage().window().maximize();
        /*TakesScreenshot ts=(TakesScreenshot) driver;
        File soutceFile=ts.getScreenshotAs(OutputType.FILE);
        File targetFile=new File(System.getProperty("user.dir")+"\\screenshots\\automation.png");
        soutceFile.renameTo(targetFile);*/

        WebElement colors=driver.findElement(By.xpath("//div[@class='form-group']"));
        File sourceFile=colors.getScreenshotAs(OutputType.FILE);
        File targetFile=new File(System.getProperty("user.dir")+"\\screenshots\\color.png");
        sourceFile.renameTo(targetFile);

        WebElement name=driver.findElement(By.xpath("//input[@id='name']"));
        File sourceFile1=name.getScreenshotAs(OutputType.FILE);
        File targetFile1=new File(System.getProperty("user.dir")+"\\screenshots\\name.png");
        sourceFile1.renameTo(targetFile1);


    }
}
