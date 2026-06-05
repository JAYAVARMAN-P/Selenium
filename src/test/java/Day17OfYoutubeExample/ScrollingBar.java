package Day17OfYoutubeExample;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class ScrollingBar {
    public static void main(String[]args) throws InterruptedException {
        WebDriver driver=new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://demo.nopcommerce.com/");
        driver.manage().window().maximize();
        JavascriptExecutor js=(JavascriptExecutor) driver;

        //scroll down the page by pixel number
        //js.executeScript("window.scrollBy(0,1200)","");
        //System.out.println(js.executeScript("return window.pageYOffset;"));

        //scroll by page till element is visible
        /*WebElement apparel=driver.findElement(By.xpath("//a[@title='Show products in category Apparel']"));
        js.executeScript("arguments[0].scrollIntoView()",apparel);
        System.out.println(js.executeScript("return window.pageYOffset"));*/

        /*WebElement featuredProducts=driver.findElement(By.xpath("//h2[contains(text(),'Featured products')]"));
        js.executeScript("arguments[0].scrollIntoView()",featuredProducts);
        System.out.println(js.executeScript("return window.pageYOffset"));*/

        /*WebElement news=driver.findElement(By.xpath("//h2[contains(text(),'News')]"));
        js.executeScript("arguments[0].scrollIntoView()",news);
        System.out.println(js.executeScript("return window.pageYOffset"));*/

        //scroll till end of the page
        js.executeScript("window.scrollBy(0,document.body.scrollHeight)");
        System.out.println(js.executeScript("return window.pageYOffset"));

        //scroll up to the initial position
        Thread.sleep(5000);
        js.executeScript("window.scrollBy(0,-document.body.scrollHeight)");
        System.out.println(js.executeScript("return window.pageYOffset"));
    }
}
