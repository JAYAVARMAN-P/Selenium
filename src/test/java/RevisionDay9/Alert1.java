package RevisionDay9;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Alert1 {
    public static void main(String[]args){
        WebDriver driver=new ChromeDriver();
        //driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
        driver.get("https://the-internet.herokuapp.com/javascript_alerts");
        driver.manage().window().maximize();
        driver.findElement(By.xpath("//button[contains(text(),'Click for JS Alert')]")).click();
        Alert alert=wait.until(ExpectedConditions.alertIsPresent());
        alert.accept();

        driver.findElement(By.xpath("//button[text()='Click for JS Confirm']")).click();
        Alert alert1=wait.until(ExpectedConditions.alertIsPresent());
        alert.dismiss();

        driver.findElement(By.xpath("//button[text()='Click for JS Prompt']")).click();
        Alert alert2=wait.until(ExpectedConditions.alertIsPresent());
        alert.sendKeys("Hello");
        alert.accept();
    }
}
