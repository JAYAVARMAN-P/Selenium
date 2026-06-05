package RevisionDay8;

import com.microsoft.schemas.office.visio.x2012.main.SectionType;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.Set;

public class Day8 {
    public static void main(String[]args) throws MalformedURLException {
        WebDriver driver=new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        //URL myUrl=new URL("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        //driver.navigate().to(myUrl);
        driver.manage().window().maximize();
        driver.findElement(By.xpath("//a[text()='OrangeHRM, Inc']")).click();
        System.out.println(driver.getTitle()+" "+driver.getCurrentUrl());
        driver.navigate().to("https://demo.nopcommerce.com/");
        System.out.println(driver.getTitle()+" "+driver.getCurrentUrl());
        driver.navigate().back();
        System.out.println(driver.getTitle()+" "+driver.getCurrentUrl());
        Set<String> pageIds=driver.getWindowHandles();
        for(String window:pageIds){
            System.out.println(window);
            String title=driver.switchTo().window(window).getTitle();
            if(title.equals("OrangeHRM")){
                driver.close();
            }
        }


    }
}
