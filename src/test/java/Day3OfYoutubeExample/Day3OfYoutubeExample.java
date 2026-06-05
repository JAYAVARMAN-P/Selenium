package Day3OfYoutubeExample;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class Day3OfYoutubeExample {
    public static void main(String[]args){
        WebDriver driver=new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.get("https://demo.nopcommerce.com/");
        //tag class
        //driver.findElement(By.cssSelector(".search-box-text")).sendKeys("iphone 16");
        //tag id
        //boolean categories=driver.findElement(By.cssSelector("div#menu-1")).isDisplayed();
        //System.out.println(categories);

        //driver.findElement(By.cssSelector("#small-searchterms")).sendKeys("laptop");
        //tag attribute
        boolean imagedisplayed=driver.findElement(By.cssSelector("img[alt='nopCommerce demo store']")).isDisplayed();
        System.out.println(imagedisplayed);
        //tag class attribute
        boolean categories=driver.findElement(By.cssSelector("button.button-2[type='button']")).isDisplayed();
        System.out.println(categories);
    }
}
