package Day14OfYoutubeExample;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.time.Month;
import java.time.Year;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DatePickerDemo3 {
    static Month converMonth(String month){
        Map<String,Month> monthMap=new HashMap<>();
        monthMap.put("January", Month.JANUARY);
        monthMap.put("February",Month.FEBRUARY);
        monthMap.put("March",Month.MARCH);
        monthMap.put("April",Month.APRIL);
        monthMap.put("May",Month.MAY);
        monthMap.put("June",Month.JUNE);
        monthMap.put("July",Month.JULY);
        monthMap.put("August",Month.AUGUST);
        monthMap.put("September",Month.SEPTEMBER);
        monthMap.put("October",Month.OCTOBER);
        monthMap.put("November",Month.NOVEMBER);
        monthMap.put("December",Month.DECEMBER);
        Month vmonth=monthMap.get(month);
        if(vmonth==null){
            System.out.print("Invalid month..");
        }
        return vmonth;
    }
    public static void main(String[]args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://jqueryui.com/datepicker/");
        driver.manage().window().maximize();
        WebElement frame1=driver.findElement(By.xpath("//iframe[@class='demo-frame']"));
        driver.switchTo().frame(frame1);
        driver.findElement(By.xpath("//input[@id='datepicker']")).click();
        String requiredYear="2026";
        String requiredMonth="August";
        String requiredDate="6";
        String currentYear=driver.findElement(By.xpath("//span[@class='ui-datepicker-year']")).getText();
        while(true){
            String currentMonth=driver.findElement(By.xpath("//span[@class='ui-datepicker-month']")).getText();
            Month reqMonth=converMonth(requiredMonth);
            Month month=converMonth(currentMonth);
            int result=reqMonth.compareTo(month);
            //future month
            if(result>0){
                driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-e']")).click();
            }
            //past month
            else if(result<0){
                driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-w']")).click();
            }
            else{
                break;
            }
        }
        List<WebElement> dates=driver.findElements(By.xpath("//table[@class='ui-datepicker-calendar']//tbody//tr//td//a"));
        for(WebElement date:dates){
            if(date.getText().equals(requiredDate)){
                date.click();
                break;
            }
        }
    }
}
