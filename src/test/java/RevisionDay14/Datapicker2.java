package RevisionDay14;

import org.apache.commons.collections4.bidimap.DualHashBidiMap;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.time.Duration;
import java.util.List;

public class Datapicker2 {
    public static void main(String[]args){
        WebDriver driver=new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://testautomationpractice.blogspot.com/");
        driver.manage().window().maximize();
        String month="Aug";
        String year="2028";
        String date="12";
        driver.findElement(By.xpath("//input[@id='txtDate']")).click();
        WebElement currentMonth=driver.findElement(By.xpath("//select[@class='ui-datepicker-month']"));
        Select select=new Select(currentMonth);
        select.selectByVisibleText(month);

        WebElement currentYear=driver.findElement(By.xpath("//select[@class='ui-datepicker-year']"));
        Select select1=new Select(currentYear);
        select1.selectByVisibleText(year);

        List<WebElement> dates=driver.findElements(By.xpath("//table[@class='ui-datepicker-calendar']//td/a"));
        for(WebElement dt : dates){
            if(dt.getText().equals(date)){
                dt.click();
                break;
            }
        }

    }
}
