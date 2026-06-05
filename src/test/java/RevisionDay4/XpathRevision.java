package RevisionDay4;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class XpathRevision {
    public static void main(String[]args){
        WebDriver driver=new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://demo.nopcommerce.com/");
        driver.manage().window().maximize();
        //Using single attribute
        //driver.findElement(By.xpath("//input[@name='q']")).sendKeys("Electronics");
        //using multiple attribute
        boolean electronicsImage=driver.findElement(By.xpath("//img[@alt='Picture for category Electronics'][@title='Show products in category Electronics']")).isDisplayed();
        System.out.println(electronicsImage);

        //and
        driver.findElement(By.xpath("//input[@type='text' and @id='small-searchterms']")).sendKeys("smartphone");

        //or
        //driver.findElement(By.xpath("//button[@class='button-1 search-box-button' or type='submit']")).click();

        //innertext
        //driver.findElement(By.xpath("//button[text()='Vote']")).click();

        //contains
        driver.findElement(By.xpath("//input[contains(@id,'pollanswers-4')]")).click();

        //starts-with
        driver.findElement(By.xpath("//input[starts-with(@id,'pollanswers')]")).click();

    }
}
