package RevisionSecondTime16;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;

public class Slider {
    public static void main(String[] args) {
        WebDriver driver=new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://demoqa.com/slider");
        driver.manage().window().maximize();
        WebElement slider=driver.findElement(By.xpath("//input[@id='slider']"));
        System.out.println(slider.getLocation());
        Actions actions=new Actions(driver);
        System.out.println(slider.getAttribute("value"));
        actions.dragAndDropBy(slider,100,0).perform();
        System.out.println(slider.getAttribute("value"));
        actions.dragAndDropBy(slider,-90,0).perform();
        System.out.println(slider.getAttribute("value"));
    }

}
