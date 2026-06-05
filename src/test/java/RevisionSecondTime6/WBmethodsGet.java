package RevisionSecondTime6;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.Set;

public class WBmethodsGet {
    public static void main(String[]args){
        WebDriver driver=new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        driver.manage().window().maximize();
        String title=driver.getTitle();
        String URL=driver.getCurrentUrl();
        String pageSource=driver.getPageSource();
        System.out.println(title+" "+URL+" ");
        driver.findElement(By.xpath("//a[@target='_blank']")).click();
        String parent=driver.getWindowHandle();
        Set<String> windows=driver.getWindowHandles();
        System.out.println(parent);
        for(String window:windows){
            System.out.println(window);
        }
    }
}
