package RevisionSecondTime14;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.safari.SafariDriver;

import java.time.Duration;
import java.util.List;

public class DatePickers {
    static void futureDate(WebDriver driver,String year,String month,String date){
        while(true){
            String actualMonth=driver.findElement(By.xpath("//span[@class='ui-datepicker-month']")).getText();
            String actualYear=driver.findElement(By.xpath("//span[@class='ui-datepicker-year']")).getText();
            if(actualYear.equals(year) && actualMonth.equals(month)){
                break;
            }
            driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-e']")).click();
        }
        List<WebElement> dates=driver.findElements(By.xpath("//table[@class='ui-datepicker-calendar']//tbody//tr//a[@class='ui-state-default']"));
        for(WebElement dat:dates){
            String dt=dat.getText();
            if(dt.equals(date)){
                dat.click();
                break;
            }
        }
    }
    public void pastDate(WebDriver driver,String year,String month,String date){
        while(true){
            String currentYear=driver.findElement(By.xpath("//span[@class='ui-datepicker-year']")).getText();
            String currentMonth=driver.findElement(By.xpath("//span[@class='ui-datepicker-month']")).getText();
            if(currentYear.equals(year) && currentMonth.equals(month)){
                break;
            }
            driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-w']")).click();
        }
        List<WebElement> dates=driver.findElements(By.xpath("//table[@class='ui-datepicker-calendar']//tbody//tr//td//a[@class='ui-state-default']"));
        for(WebElement dat:dates){
            String dt=dat.getText();
            if(dt.equals(date)){
                dat.click();
                break;
            }
        }
    }
    public static void main(String[]args){
        WebDriver driver=new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://jqueryui.com/datepicker/");
        driver.manage().window().maximize();
        WebElement frame=driver.findElement(By.xpath("//iframe[@class='demo-frame']"));
        driver.switchTo().frame(frame);
        driver.findElement(By.xpath("//input[@id='datepicker']")).click();
        String reqYear="2024";
        String reqMonth="May";
        String reqDate="21";
        //futureDate(driver,reqYear,reqMonth,reqDate);

    }
}
