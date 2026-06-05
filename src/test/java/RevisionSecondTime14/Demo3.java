package RevisionSecondTime14;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.time.Month;
import java.util.HashMap;
import java.util.Map;

public class Demo3 {
    public static Month convertMonth(String month){
        Map<String,Month> monthMap=new HashMap<>();
        monthMap.put("January",Month.JANUARY);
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
            System.out.println("Invalid month");
        }
        return vmonth;
    }
    public static void main(String[]args){
        WebDriver driver=new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://jqueryui.com/datepicker/");
        driver.manage().window().maximize();
        WebElement frame=driver.findElement(By.xpath("//iframe[@class='demo-frame']"));
        driver.switchTo().frame(frame);
        String year="2026";
        String month="January";
        String date="25";
        driver.findElement(By.xpath("//input[@id='datepicker']")).click();
        while(true){
            String currentMonth=driver.findElement(By.xpath("//span[@class='ui-datepicker-month']")).getText();
            Month cMonth=convertMonth(currentMonth);
            Month rMonth=convertMonth(month);
            int result=rMonth.compareTo(cMonth);
            if(result>0){
                driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-e']")).click();
            }else if(result<0){
                driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-w']")).click();
            }else if(result==0){
                break;
            }
        }

    }
}
