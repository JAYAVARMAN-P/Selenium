package RevisionDay12;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class AutoDropDown {
    public static void main(String[]args) throws InterruptedException {
        WebDriver driver=new ChromeDriver();
        WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
        driver.get("https://www.google.com/?zx=1777402323666");
        driver.manage().window().maximize();
        driver.findElement(By.xpath("//textarea[@id='APjFqb']")).sendKeys("Selenium");
        List<WebElement> options=wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//ul[@role='listbox']//li")));
        System.out.println(options.size());
        for(WebElement option:options){
            String op=option.getText();
            if(op.toLowerCase().equals("selenium rich foods")){
                wait.until(ExpectedConditions.elementToBeClickable(option)).click();
                break;
            }
        }
    }
}
