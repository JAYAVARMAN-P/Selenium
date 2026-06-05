package RevisionDay1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Video1Revison {
    public static void main(String[]args){
        WebDriver driver=new ChromeDriver();
        driver.get("https://www.roboform.com/filling-test-all-fields");
        driver.manage().window().maximize();
        if(driver.getTitle().equals("RoboForm Tutorials - Form Filler: Filling Your Information into Online Forms with One Click")){
            System.out.println("Test passed");
        }else{
            System.out.println("Test failed");
        }
    }
}
