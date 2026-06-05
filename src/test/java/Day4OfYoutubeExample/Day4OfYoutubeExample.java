package Day4OfYoutubeExample;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class Day4OfYoutubeExample {
    public static void main(String[]args){
        WebDriver driver=new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://demo.nopcommerce.com/");
        driver.manage().window().maximize();
        //xpath with single attributes
        //driver.findElement(By.xpath("//input[@type='text']")).sendKeys("iphone");
        //xpath with multiple attributes
        //driver.findElement(By.xpath("//input[@type='text'][@id='small-searchterms']")).sendKeys("iphone");
        //xpath with and or operators
        //driver.findElement(By.xpath("//input[@type='text' and @placeholder='Search store']")).sendKeys("Macbook");
        //driver.findElement(By.xpath("//input[@type='text' or @placeholder='sdhaghaa']")).sendKeys("laptop");

        //innerText
        //driver.findElement(By.xpath("//button[text()='Vote']")).click();

        //xpath with contains
        //driver.findElement(By.xpath("//button[contains(@class,'vote-poll-button')]")).click();
        //driver.findElement(By.xpath("//input[contains(@id,'pollanswers-2')]")).click();

        //xpath with starts-with
        driver.findElement(By.xpath("//input[starts-with(@id,'pollanswers-1')]")).click();
    }
}
