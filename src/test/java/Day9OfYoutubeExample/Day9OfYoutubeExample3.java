package Day9OfYoutubeExample;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Day9OfYoutubeExample3 {
    public static void main(String[]args) throws InterruptedException {
        WebDriver driver=new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://mypage.rediff.com/");
        driver.manage().window().maximize();
        driver.findElement(By.xpath("//input[@id='btnLogin']")).click();
        WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
        Alert alert=wait.until(ExpectedConditions.alertIsPresent());
        alert.accept();
    }
}
