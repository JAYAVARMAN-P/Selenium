package RevisionSecondTime3;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class Day3 {
    public static void main(String[]args){
        WebDriver driver=new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://demo.nopcommerce.com/");
        driver.manage().window().maximize();
        //driver.findElement(By.cssSelector("input#small-searchterms")).sendKeys("Mac");
        driver.findElement(By.cssSelector("#small-searchterms")).sendKeys("Mac");
        //driver.findElement(By.cssSelector(".button-1.search-box-button")).click();
        driver.findElement(By.cssSelector("input[id='newsletter-email']")).sendKeys("abc@gmail.com");
        driver.findElement(By.cssSelector("button.button-1.newsletter-subscribe-button[id='newsletter-subscribe-button']")).click();
    }
}
