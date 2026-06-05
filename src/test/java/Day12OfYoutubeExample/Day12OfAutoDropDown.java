package Day12OfYoutubeExample;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Collections;
import java.util.List;

public class Day12OfAutoDropDown {
    public static void main(String[]args) throws InterruptedException {
        WebDriver driver=new ChromeDriver();
        WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
        driver.get("https://www.google.com/?zx=1777402323666");
        driver.manage().window().maximize();
        driver.findElement(By.xpath("//textarea[@id='APjFqb']")).sendKeys("Selenium");
        List<WebElement> list= wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//ul[@role='listbox']//li//span")));
        System.out.println(list.size());
        for(int i=0;i<list.size();i++){
            String text=list.get(i).getText();
            System.out.println(text);
            if(text.toLowerCase().contains("selenium rich foods")){
                list.get(i).click();
                break;
            }
        }
    }
}
