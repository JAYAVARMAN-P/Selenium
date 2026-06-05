package RevisionDay17;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class JavaScriptExecutor {
    public static void main(String[]args){
        WebDriver driver=new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://testautomationpractice.blogspot.com/");
        driver.manage().window().maximize();
        JavascriptExecutor js=(JavascriptExecutor) driver;
        WebElement name=driver.findElement(By.xpath("//input[@id='name']"));
        js.executeScript("arguments[0].setAttribute('value','Jayavarman')",name);
        WebElement email=driver.findElement(By.xpath("//input[@id='email']"));
        js.executeScript("arguments[0].setAttribute('value','varma@gmail.com')",email);
        WebElement phone=driver.findElement(By.xpath("//input[@id='phone']"));
        js.executeScript("arguments[0].setAttribute('value','9876543210')",phone);
        WebElement address=driver.findElement(By.id("textarea"));
        js.executeScript("arguments[0].value='chennai';",address);
        WebElement radioBtn=driver.findElement(By.xpath("//input[@id='male']"));
        js.executeScript("arguments[0].click()",radioBtn);
        WebElement sunday=driver.findElement(By.xpath("//input[@id='sunday']"));
        js.executeScript("arguments[0].click()",sunday);
        WebElement monday=driver.findElement(By.xpath("//input[@id='monday']"));
        js.executeScript("arguments[0].click()",monday);
    }
}
