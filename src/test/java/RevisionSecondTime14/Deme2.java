package RevisionSecondTime14;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.time.Duration;
import java.util.List;

public class Deme2 {
    public static void main(String[]args){
        WebDriver driver=new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://testautomationpractice.blogspot.com/");
        driver.manage().window().maximize();
        driver.findElement(By.xpath("//input[@id='txtDate']")).click();
        WebElement year=driver.findElement(By.xpath("//select[@class='ui-datepicker-year']"));
        Select select1=new Select(year);
        select1.selectByVisibleText("2028");
        WebElement month=driver.findElement(By.xpath("//select[@class='ui-datepicker-month']"));
        Select select2=new Select(month);
        select2.selectByVisibleText("Aug");
        String reqDate="9";
        List<WebElement> dates=driver.findElements(By.xpath("//table[@class='ui-datepicker-calendar']//tbody//tr//a[@class='ui-state-default']"));
        for(WebElement date:dates){
            String dt=date.getText();
            if(dt.equals(reqDate)){
                date.click();
                break;
            }
        }
    }
}
