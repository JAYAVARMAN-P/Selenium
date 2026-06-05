package RevisionSecondTime16;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;
import java.util.Set;

public class NewTab {
    public static void main(String[] args) {
        WebDriver driver=new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://demo.nopcommerce.com/");
        driver.manage().window().maximize();
        WebElement register=driver.findElement(By.xpath("//a[@class='ico-register']"));
        Actions actions=new Actions(driver);
        actions.keyDown(Keys.CONTROL).click(register).keyUp(Keys.CONTROL).perform();
        Set<String> windows=driver.getWindowHandles();
        String parent=driver.getWindowHandle();
        for(String window:windows){
            if(!parent.equals(window)){
                driver.switchTo().window(window);
            }
        }
        System.out.println(driver.getTitle());
    }
}
