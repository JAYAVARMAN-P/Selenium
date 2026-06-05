package RevisionDay1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class Revise1 {
    public static void main(String[]args){
        WebDriver driver=new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://testautomationpractice.blogspot.com/");
        driver.manage().window().maximize();
        String title=driver.getTitle();
        if(title.equals("Automation Testing Practice")){
            System.out.println("Title is matched");
        }else{
            System.out.println("Title is not equal");
        }
    }
}
