package RevisionSecondTime4;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class Day4 {
    public static void main(String[]args){
        WebDriver driver=new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://demo.nopcommerce.com/");
        driver.manage().window().maximize();
        String name=driver.findElement(By.xpath("/html/body/div/header/div/div[2]/div/ul/li[2]/a")).getText();
        System.out.println(name);
        driver.findElement(By.xpath("//input[@id='small-searchterms'][@name='q']")).sendKeys("Mac");
        //driver.findElement(By.xpath("//button[@type='submit' and @class='button-1 search-box-button']")).click();
        //driver.findElement(By.xpath("//button[@type='sert' or @class='button-2 product-box-add-to-cart-button']")).click();
        boolean excel=driver.findElement(By.xpath("//label[text()='Excellent']")).isDisplayed();
        System.out.println(excel);
        String vote=driver.findElement(By.xpath("//button[contains(text(),'Vote')]")).getText();
        if(vote.equals("Vote")){
            System.out.println("Correct");
        }else{
            System.out.println("Wrong");
        }
    }
}
