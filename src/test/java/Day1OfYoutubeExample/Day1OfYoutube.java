package Day1OfYoutubeExample;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class Day1OfYoutube {
    public static void main(String[] args){
        WebDriver driver =new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.opencart.com/index.php?route=cms/demo");
        String actualTitle=driver.getTitle();
        if(actualTitle.equals("OpenCart - Demo")){
            System.out.println("Test Passed");
        }else{
            System.out.println("Test failed");
        }
    }

    public static class Day1OfExample3 {
        public static void main(String[]args){
            WebDriver driver=new ChromeDriver();
            driver.manage().window().maximize();
            driver.get("https://www.roboform.com/filling-test-all-fields");
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            WebElement month=driver.findElement(By.name("66mm"));
            month.click();
            month.sendKeys("Jul");
            month.click();
            WebElement day=driver.findElement(By.name("67dd"));
            day.click();
            day.sendKeys("01");
            day.click();
            WebElement year= driver.findElement(By.name("68yy"));
            year.click();
            year.sendKeys("1921");
            year.click();
            WebElement reset=driver.findElement(By.xpath("//input[@value='Reset']"));
            reset.click();
        }
    }
}
//practiced using youtube
