package RevisionSecondTIme9;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class AuthenticatedAlert {
    public static void main(String[]args){
        WebDriver driver=new ChromeDriver();
        driver.get("https://jayavarman:jayavarman@the-internet.herokuapp.com/basic_auth");
        driver.manage().window().maximize();

    }
}
