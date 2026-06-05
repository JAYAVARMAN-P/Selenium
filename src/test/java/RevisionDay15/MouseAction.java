package RevisionDay15;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;

public class MouseAction {
    public static void main(String[]args){
        WebDriver driver=new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://the-internet.herokuapp.com/hovers");
        driver.manage().window().maximize();
        WebElement img=driver.findElement(By.xpath("/html/body/div[2]/div/div/div[1]/img"));
        WebElement user=driver.findElement(By.xpath("/html/body/div[2]/div/div/div[1]/div/a"));
        Actions actions=new Actions(driver);
        actions.moveToElement(img).moveToElement(user).click().perform();
    }
}
