package Day9OfYoutubeExample;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Day9OfYoutubeExample2 {
    public static void main(String[]args){
        WebDriver driver=new ChromeDriver();
        //driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        //using explicit wait
        WebDriverWait expWait=new WebDriverWait(driver,Duration.ofSeconds(10));

        driver.get("https://the-internet.herokuapp.com/javascript_alerts");
        driver.manage().window().maximize();


        //normal alert
        driver.findElement(By.xpath("//button[contains(text(),'Click for JS Alert')]")).click();
        Alert myalert=expWait.until(ExpectedConditions.alertIsPresent());
        System.out.println(myalert.getText());
        myalert.accept();
        //driver.switchTo().alert().accept();

        //confirm alert
        driver.findElement(By.xpath("//button[contains(text(),'Click for JS Confirm')]")).click();
        Alert alert=driver.switchTo().alert();
        System.out.println(alert.getText());
        alert.dismiss();

        //prompt alert
        driver.findElement((By.xpath("//button[@onclick='jsPrompt()']"))).click();
        System.out.println(alert.getText());
        alert.sendKeys("Jayavarman");
        alert.accept();
    }
}
