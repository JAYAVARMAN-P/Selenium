package RevisionSecondTime8;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.Set;

public class NavigationDemo {
    public static void main(String[]args) throws MalformedURLException, InterruptedException {
        WebDriver driver=new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        //driver.get("https://demo.nopcommerce.com/");
        //driver.navigate().to("https://demo.nopcommerce.com/");
        URL myURL=new URL("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        driver.navigate().to(myURL);
        driver.manage().window().maximize();
        driver.findElement(By.xpath("//a[@target='_blank']")).click();
        Set<String> allWindows=driver.getWindowHandles();
        String parentWIndow=driver.getWindowHandle();
        for(String window:allWindows){
            String title=driver.switchTo().window(window).getTitle();
            if(title.equals("OrangeHRM: All in One HR Software for Businesses | OrangeHRM")){
                driver.switchTo().window(window);
                driver.navigate().refresh();
            }
        }
        driver.get("https://demo.nopcommerce.com/");
        driver.navigate().back();
        Thread.sleep(3000);
        driver.navigate().refresh();
        driver.navigate().forward();

    }
}
