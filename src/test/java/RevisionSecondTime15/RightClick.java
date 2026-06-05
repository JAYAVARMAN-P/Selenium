package RevisionSecondTime15;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;

public class RightClick {
    public static void main(String[]args){
        WebDriver driver=new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://swisnl.github.io/jQuery-contextMenu/demo.html");
        driver.manage().window().maximize();
        Actions actions=new Actions(driver);
        WebElement rtClick=driver.findElement(By.xpath("//span[@class='context-menu-one btn btn-neutral']"));
        actions.contextClick(rtClick).perform();
        driver.findElement(By.xpath("/html/body/ul/li[3]")).click();
        driver.switchTo().alert().accept();
    }
}
