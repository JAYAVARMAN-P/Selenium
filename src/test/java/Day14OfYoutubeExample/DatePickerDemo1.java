package Day14OfYoutubeExample;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.List;

public class DatePickerDemo1 {
    static void selectFutureDate(WebDriver driver,String year,String month,String date){
        while(true){
            //Finding month and year
            String currentYear=driver.findElement(By.xpath("//span[@class='ui-datepicker-year']")).getText();
            String currentMonth=driver.findElement(By.xpath("//span[@class='ui-datepicker-month']")).getText();
            if(currentYear.equals(year) && currentMonth.equals(month)){
                break;
            }
            //moving to next month
            driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-e']")).click();

            //moving to previous month
            //driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-w']")).click();

        }

        //Date
        List<WebElement> dates=driver.findElements(By.xpath("//table[@class='ui-datepicker-calendar']//tbody//tr//td//a"));
        for(WebElement dt:dates){
            if(dt.getText().equals(date)){
                dt.click();
                break;
            }
        }
    }

    //Select the past
    static void selectPastDate(WebDriver driver,String year,String month,String date) {
        while (true) {
            //Finding month and year
            String currentYear = driver.findElement(By.xpath("//span[@class='ui-datepicker-year']")).getText();
            String currentMonth = driver.findElement(By.xpath("//span[@class='ui-datepicker-month']")).getText();
            if (currentYear.equals(year) && currentMonth.equals(month)) {
                break;
            }
            //moving to next month
            //driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-e']")).click();

            //moving to previous month
            driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-w']")).click();

        }

        //Date
        List<WebElement> dates = driver.findElements(By.xpath("//table[@class='ui-datepicker-calendar']//tbody//tr//td//a"));
        for (WebElement dt : dates) {
            if (dt.getText().equals(date)) {
                dt.click();
                break;
            }
        }
    }

    public static void main(String[]args){
        WebDriver driver=new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://jqueryui.com/datepicker/");
        driver.manage().window().maximize();
        WebElement frame1=driver.findElement(By.xpath("//iframe[@class='demo-frame']"));
        driver.switchTo().frame(frame1);
        driver.findElement(By.xpath("//input[@id='datepicker']")).click();

        //Method 1 - using sendKeys()
        //driver.findElement(By.xpath("//input[@id='datepicker']")).sendKeys("05/21/2005");

        //Method 2 - using datepicker
        String year="2022";
        String month="August";
        String date="25";
        //selectFutureDate(driver,year,month,date);
        selectPastDate(driver,year,month,date);

    }
}
