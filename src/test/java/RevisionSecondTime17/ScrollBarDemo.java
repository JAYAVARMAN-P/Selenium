package RevisionSecondTime17;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class ScrollBarDemo {
    public static void main(String[] args) {
        WebDriver driver=new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://testautomationpractice.blogspot.com/");
        driver.manage().window().maximize();
        JavascriptExecutor js=(JavascriptExecutor) driver;
        /*js.executeScript("window.scrollBy(0,1300)");
        System.out.println(js.executeScript("return window.pageYOffset;"));*/

        /*WebElement datePicker=driver.findElement(By.xpath("//input[@id='datepicker']"));
        js.executeScript("arguments[0].scrollIntoView()",datePicker);
        System.out.println(js.executeScript("return window.pageYOffset;"));*/

        /*WebElement staticTable=driver.findElement(By.xpath("//h2[contains(text(),'Static Web Table')]"));
        js.executeScript("arguments[0].scrollIntoView()",staticTable);
        System.out.println(js.executeScript("return window.pageYOffset;"));*/


        js.executeScript("window.scrollBy(0,document.body.scrollHeight)");
        System.out.println(js.executeScript("return window.pageYOffset"));

        js.executeScript("window.scrollBy(0,-document.body.scrollHeight)");
        System.out.println(js.executeScript("return window.pageYOffset"));
    }
}
