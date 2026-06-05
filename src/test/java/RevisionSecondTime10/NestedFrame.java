package RevisionSecondTime10;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class NestedFrame {
    public static void main(String[]args){
        WebDriver driver=new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://demoqa.com/nestedframes");
        driver.manage().window().maximize();
        WebElement parentFrame=driver.findElement(By.xpath("//iframe[@id='frame1']"));
        driver.switchTo().frame(parentFrame);
        WebElement childeFrame=driver.findElement(By.xpath("//iframe[@srcdoc='<p>Child Iframe</p>']"));
        driver.switchTo().frame(childeFrame);
        String text=driver.findElement(By.xpath("//p[contains(text(),'Child Iframe')]")).getText();
        System.out.println(text);
        driver.switchTo().defaultContent();
    }
}
