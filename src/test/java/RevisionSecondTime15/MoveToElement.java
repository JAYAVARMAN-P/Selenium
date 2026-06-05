package RevisionSecondTime15;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;

public class MoveToElement {
    public static void main(String[]args){
        WebDriver driver=new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://the-internet.herokuapp.com/hovers");
        driver.manage().window().maximize();
        Actions action =new Actions(driver);
        WebElement image=driver.findElement(By.xpath("/html/body/div[2]/div/div/div[1]/img"));
        WebElement link=driver.findElement(By.xpath("/html/body/div[2]/div/div/div[1]/div/a"));
        action.moveToElement(image).moveToElement(link).click().perform();
    }

}
