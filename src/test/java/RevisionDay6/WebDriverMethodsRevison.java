package RevisionDay6;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class WebDriverMethodsRevison {
    public static void main(String[]args){
        WebDriver driver=new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        driver.manage().window().maximize();
        System.out.println(driver.getTitle());
        System.out.println(driver.getCurrentUrl());
        //System.out.println(driver.getPageSource());
        String pageId=driver.getWindowHandle();
        System.out.println(pageId);
        boolean logoDsiplayed=driver.findElement(By.xpath("//div[@class='orangehrm-login-branding']")).isDisplayed();
        System.out.println(logoDsiplayed);
        boolean logo=driver.findElement(By.xpath("//div[@class='orangehrm-login-logo-mobile']")).isDisplayed();
        System.out.println(logo);
        boolean btnEnabled=driver.findElement(By.xpath("//button[@type='submit']")).isEnabled();
        System.out.println(btnEnabled);
    }
}
