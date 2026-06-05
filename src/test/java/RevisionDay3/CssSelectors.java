package RevisionDay3;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class CssSelectors {
    public static void main(String[]args){
        WebDriver driver=new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://demo.nopcommerce.com/");
        driver.manage().window().maximize();
        //tag#id
        //driver.findElement(By.cssSelector("input#small-searchterms")).sendKeys("Mac");
        driver.findElement(By.cssSelector("#small-searchterms")).sendKeys("Laptop");

        //tag.classname
        //driver.findElement(By.cssSelector("button.button-1")).click();
        //driver.findElement(By.cssSelector(".button-1")).click();

        //tag attribute
        //driver.findElement(By.cssSelector("a[title='Show products in category Apparel']")).click();
        boolean logoDisplayed=driver.findElement(By.cssSelector("img[alt='nopCommerce demo store']")).isDisplayed();
        System.out.println(logoDisplayed);

        //tag class attribute
        driver.findElement(By.cssSelector("button.button-2[type='button']")).click();

    }
}
