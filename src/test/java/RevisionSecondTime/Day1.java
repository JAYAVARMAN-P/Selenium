package RevisionSecondTime;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Day1 {
    public static void main(String[]args){
        WebDriver driver=new ChromeDriver();
        driver.get("https://demo.nopcommerce.com/");
        String actualTitle=driver.getTitle();
        if(actualTitle.equals("nopCommerce demo store. Home page title")){
            System.out.println("Test passed");
        }else{
            System.out.println("Test failed");
        }
        driver.quit();
    }
}
