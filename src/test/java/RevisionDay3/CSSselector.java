package RevisionDay3;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class CSSselector {
    public static void main(String[]args){
        WebDriver driver=new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://testautomationpractice.blogspot.com/");
        driver.manage().window().maximize();
        driver.findElement(By.cssSelector("#name")).sendKeys("Mac");
        driver.findElement(By.cssSelector(".form-check-input")).click();
        driver.findElement(By.cssSelector("input[placeholder='Enter Phone']")).sendKeys("1234567890");
        driver.findElement(By.cssSelector("textarea.form-control[id='textarea']")).sendKeys("Hello");
    }
}
