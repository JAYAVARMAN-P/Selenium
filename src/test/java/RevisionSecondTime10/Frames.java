package RevisionSecondTime10;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class Frames {
    public static void main(String[]args){
        WebDriver driver=new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://the-internet.herokuapp.com/iframe");
        driver.manage().window().maximize();
        WebElement frames=driver.findElement(By.xpath("//iframe[@id='mce_0_ifr']"));
        driver.switchTo().frame(frames);
        String p=driver.findElement(By.xpath("//p[contains(text(),'Your content goes here.')]")).getText();
        System.out.println(p);
        driver.switchTo().defaultContent();

    }
}