package RevisionSecondTime2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.List;

public class Day2 {
    public static void main(String[]args){
        WebDriver driver=new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://demo.nopcommerce.com/");
        driver.manage().window().maximize();
        driver.findElement(By.name("q")).sendKeys("Iphone");
        boolean categories=driver.findElement(By.id("menu-1")).isDisplayed();
        //driver.findElement(By.linkText("Forums")).click();
        //driver.findElement(By.partialLinkText("Docu")).click();
        List<WebElement> totalAnchotTag=driver.findElements(By.tagName("a"));
        System.out.println(totalAnchotTag.size());
        for(WebElement a: totalAnchotTag){
            System.out.println(a.getText());
        }
        int classees=driver.findElements(By.className("button-2")).size();
        System.out.println(classees);
    }
}
