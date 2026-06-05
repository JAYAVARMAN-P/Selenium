package Day16OfYoutubeExample;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;

public class SliderPractice {
    public static void main(String[]args){
        WebDriver driver=new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://demoqa.com/slider");
        driver.manage().window().maximize();
        WebElement slider=driver.findElement(By.xpath("//input[@class='range-slider range-slider--primary']"));
        System.out.println("Before action "+slider.getAttribute("value"));
        Actions actions=new Actions(driver);
        //Sliding forward
        actions.dragAndDropBy(slider,100,0).perform();
        System.out.println("After action "+slider.getAttribute("value"));

        //Sliding backward
        actions.dragAndDropBy(slider,-120,0).perform();
        System.out.println("BackWard sliding "+slider.getAttribute("Value"));
    }
}
