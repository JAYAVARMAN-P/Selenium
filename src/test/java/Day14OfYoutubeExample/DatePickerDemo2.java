package Day14OfYoutubeExample;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.time.Duration;
import java.util.List;

public class DatePickerDemo2 {
    public static void main(String[]args){
        WebDriver driver=new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://testautomationpractice.blogspot.com/");
        driver.manage().window().maximize();
        String requiredYear="2024";
        String requiredMonth="Jul";
        String requiredDate="15";

        //requiredYear
        driver.findElement(By.xpath("//input[@id='txtDate']")).click();
        WebElement currentYear=driver.findElement(By.xpath("//select[@class='ui-datepicker-year']"));
        Select select=new Select(currentYear);
        select.selectByVisibleText(requiredYear);

        //requiredMonth
        WebElement currentMonth=driver.findElement(By.xpath("//select[@class='ui-datepicker-month']"));
        Select select1=new Select(currentMonth);
        select1.selectByVisibleText(requiredMonth);

        //requiredDate
        List<WebElement> dates=driver.findElements(By.xpath("//table[@class='ui-datepicker-calendar']//tbody//tr//td//a"));
        for(WebElement date:dates){
            if(date.getText().equals(requiredDate)){
                date.click();
                break;
            }
        }

    }
}
