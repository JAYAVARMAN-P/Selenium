package Day18OfYoutubeExample;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.File;
import java.time.Duration;

public class ScreenShotsDemo {
    public static void main(String[]args){
        WebDriver driver=new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://demo.nopcommerce.com/");
        driver.manage().window().maximize();

        //ScreenShot of full webpage
        /*TakesScreenshot ts=(TakesScreenshot) driver;
        File sourceFile=ts.getScreenshotAs(OutputType.FILE);
        File targetFile=new File(System.getProperty("user.dir")+"\\screenshots\\fullpage.png");
        sourceFile.renameTo(targetFile);//copy sourceFile to targetFile*/

        //specific area of the page
        WebElement featuredProduct=driver.findElement(By.xpath("//section[@class='product-grid home-page-product-grid']"));
        File sourceFile1=featuredProduct.getScreenshotAs(OutputType.FILE);
        File targetFile1=new File(System.getProperty("user.dir")+"\\screenshots\\featured.png");
        sourceFile1.renameTo(targetFile1);

        WebElement news=driver.findElement(By.xpath("//div[@class='news-items']"));
        File sourceFile2=news.getScreenshotAs(OutputType.FILE);
        File targetFile2=new File(System.getProperty("user.dir")+"\\screenshots\\news.png");
        sourceFile2.renameTo(targetFile2);

        //screenshot of webELement
        WebElement logo=driver.findElement(By.xpath("//img[@alt='nopCommerce demo store']"));
        File sourceFile3=logo.getScreenshotAs(OutputType.FILE);
        File targetFile3=new File(System.getProperty("user.dir")+"\\screenshots\\logo.png");
        sourceFile3.renameTo(targetFile3);

    }
}
