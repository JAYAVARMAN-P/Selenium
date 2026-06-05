package Day17OfYoutubeExample;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class JavascriptExecutorDemo {
    public static void main(String[]args){
        WebDriver driver=new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://testautomationpractice.blogspot.com/");
        driver.manage().window().maximize();
        JavascriptExecutor js=(JavascriptExecutor)driver;
        WebElement firstName=driver.findElement(By.xpath("//input[@id='name']"));
        WebElement email=driver.findElement(By.xpath("//input[@id='email']"));
        js.executeScript("arguments[0].setAttribute('value','Jayavarman');arguments[1].setAttribute('value','jayavarmanoff@gmail.com');",firstName,email);
        //js.executeScript("arguments[0].setAttribute('value','jayavarmanoff@gmail.com')",email);
        WebElement phoneNo=driver.findElement(By.xpath("//input[@id='phone']"));
        js.executeScript("arguments[0].setAttribute('value','6380760216')",phoneNo);

        WebElement sunday=driver.findElement(By.xpath("//input[@id='sunday']"));
        js.executeScript("arguments[0].click()",sunday);
        WebElement maleBtn=driver.findElement(By.xpath("//input[@id='male']"));
        js.executeScript("arguments[0].click()",maleBtn);
        WebElement monday=driver.findElement(By.xpath("//input[@id='monday']"));
        js.executeScript("arguments[0].click()",monday);

    }

}
