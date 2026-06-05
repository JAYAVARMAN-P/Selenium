package RevisionDay15;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;

public class DoubleClick {
    public static void main(String[]args){
        WebDriver driver=new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://www.w3schools.com/tags/tryit.asp?filename=tryhtml5_ev_ondblclick3");
        driver.manage().window().maximize();
        driver.switchTo().frame("iframeResult");
        WebElement field1= driver.findElement(By.xpath("//input[@id='field1']"));
        field1.clear();
        field1.sendKeys("Welcome to double click");
        WebElement field2=driver.findElement(By.xpath("//input[@id='field2']"));
        WebElement button=driver.findElement(By.xpath("//button[@ondblclick='myFunction()']"));
        Actions actions=new Actions(driver);
        actions.doubleClick(button).perform();
        String text2=field2.getAttribute("value");
        if(text2.equals("Welcome to double click")){
            System.out.println("double click passed");
        }else{
            System.out.println("Failed");
        }
    }
}
