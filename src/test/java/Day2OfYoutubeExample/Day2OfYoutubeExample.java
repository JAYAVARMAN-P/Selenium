package Day2OfYoutubeExample;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.List;

public class Day2OfYoutubeExample {
    public static void main(String[]args) throws InterruptedException {
        WebDriver driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        System.out.println("Title of the page "+driver.getTitle());
        //name
        driver.findElement(By.name("username")).sendKeys("Admin");
        //id
        //driver.findElement(By.id("_r_6_")).sendKeys("Varman");
        //linkText
        //driver.findElement(By.linkText("Forgotten password?")).click();
        //partialLinkText
        //driver.findElement(By.partialLinkText("Create new")).click();
        //className
        List<WebElement> classes=driver.findElements(By.className("oxd-text"));
        System.out.println("Classes with name of oxd-test "+classes.size());
        List<WebElement> tagNames=driver.findElements(By.tagName("div"));
        System.out.println("Total number of div tags "+tagNames.size());
    }
}
