package Day6OfYoutubeExample;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.Set;

public class Day6OfYoutubeExample {
    public static void main(String[]args){
        WebDriver driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        //get methods
        System.out.println("TItle of the webPage "+driver.getTitle());
        System.out.println(driver.getCurrentUrl());
        //System.out.println(driver.getPageSource());
        String windowId=driver.getWindowHandle();
        System.out.println(windowId);
        //driver.findElement(By.xpath("//a[contains(text(),'OrangeHRM, Inc')]")).click();
        Set<String> windowIds=driver.getWindowHandles();
        /*for(String window:windowIds){
            System.out.print(window+" ");
        }
        System.out.println(windowIds);*/

        //Browser methods
        //driver.close();
        //driver.quit();

        //conditional methods
        //isDisplayed()
        boolean logo=driver.findElement(By.cssSelector("div.orangehrm-login-branding")).isDisplayed();
        System.out.println("Logo is displayed "+logo);

        boolean image=driver.findElement(By.cssSelector("div.orangehrm-login-slot")).isDisplayed();
        System.out.println("Image is displayed "+image);

        //isEnabled
        boolean buttonEnabled=driver.findElement(By.xpath("//button[@type='submit']")).isEnabled();
        System.out.println(buttonEnabled);

        //isSelected()

    }
}
