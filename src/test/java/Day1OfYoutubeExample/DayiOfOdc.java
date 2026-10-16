package Day1OfYoutubeExample;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class DayiOfOdc {
    public static void main(String[]args) throws InterruptedException {
        WebDriver driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.facebook.com/");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        System.out.println("Title of webpage: "+driver.getTitle());
        WebElement email=driver.findElement(By.name("email"));
        email.sendKeys("varma@gmail.com");
        WebElement password=driver.findElement(By.name("pass"));
        password.sendKeys("Jayavarman");
        Thread.sleep(5000);
        email.clear();
        password.clear();
    }

}
//learned by youtube