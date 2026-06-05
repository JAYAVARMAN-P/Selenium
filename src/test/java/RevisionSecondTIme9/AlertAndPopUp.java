package RevisionSecondTIme9;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AlertAndPopUp {
    public static void main(String[]args){
        WebDriver driver=new ChromeDriver();
        WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
        driver.get("https://the-internet.herokuapp.com/javascript_alerts");
        driver.manage().window().maximize();
        driver.findElement((By.xpath("//button[contains(text(),'Click for JS Alert')]"))).click();
        Alert alert=wait.until(ExpectedConditions.alertIsPresent());
        System.out.println(alert.getText());
        alert.accept();

        driver.findElement(By.xpath("//button[contains(text(),'Click for JS Confirm')]")).click();
        Alert alert1=driver.switchTo().alert();
        System.out.println(alert.getText());
        alert1.dismiss();


        driver.findElement(By.xpath("//button[contains(text(),'Click for JS Prompt')]")).click();
        Alert alert2=driver.switchTo().alert();
        alert2.sendKeys("Hello");
        System.out.println(alert2);
        alert2.accept();


    }
}
