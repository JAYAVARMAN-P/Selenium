package RevisionDay18;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.File;
import java.time.Duration;

public class ScreenShots {
    public static void main(String[] args) {
        WebDriver driver=new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://demo.nopcommerce.com/");
        driver.manage().window().maximize();
        TakesScreenshot ts=(TakesScreenshot) driver;
        /*File sourceFile=ts.getScreenshotAs(OutputType.FILE);
        File targetFile=new File(System.getProperty("user.dir")+"\\screenshots\\fullpng.png");
        sourceFile.renameTo(targetFile);*/

        WebElement store=driver.findElement(By.xpath("//h2[text()='Featured products']"));
        File sourceFile=store.getScreenshotAs(OutputType.FILE);
        File targetFile=new File(System.getProperty("user.dir")+"\\screenshots\\s.png");
        sourceFile.renameTo(targetFile);


    }
}
