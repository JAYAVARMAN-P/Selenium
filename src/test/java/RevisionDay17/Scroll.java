package RevisionDay17;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class Scroll {
    public static void main(String[]args){
        WebDriver driver=new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://demo.nopcommerce.com/");
        driver.manage().window().maximize();
        JavascriptExecutor js=(JavascriptExecutor) driver;
        //js.executeScript("window.scrollBy(0,700)","");
        //System.out.println(js.executeScript("return window.pageYOffset;"));

        /*WebElement news=driver.findElement(By.xpath("//h2[text()='News']"));
        js.executeScript("arguments[0].scrollIntoView()",news);
        System.out.println(js.executeScript("return window.pageYOffset"));*/

        /*WebElement details=driver.findElement(By.xpath("//a[@class='read-more']"));
        js.executeScript("arguments[0].scrollIntoView()",details);
        System.out.println(js.executeScript("return window.pageYOffset"));*/

        /*WebElement store=driver.findElement(By.xpath("//h2[text()='Welcome to our store']"));
        js.executeScript("arguments[0].scrollIntoView()",store);
        System.out.println(js.executeScript("return window.pageYOffset"));*/

        js.executeScript("window.scrollBy(0,document.body.scrollHeight)");
        System.out.println(js.executeScript("return window.pageYOffset"));

        js.executeScript("window.scrollBy(0,-document.body.scrollHeight)");
        System.out.println(js.executeScript("return window.pageYOffset"));
    }
}
