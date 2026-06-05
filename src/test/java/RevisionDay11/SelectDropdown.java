package RevisionDay11;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.time.Duration;
import java.util.List;

public class SelectDropdown {
    public static void main(String[]args){
        WebDriver driver=new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://testautomationpractice.blogspot.com/");
        driver.manage().window().maximize();
        WebElement country=driver.findElement(By.xpath("//select[@id='country']"));
        Select select =new Select(country);
        //select.selectByVisibleText("Canada");
        //select.selectByValue("australia");
        select.selectByIndex(4);
        List<WebElement> options=select.getOptions();
        for(WebElement option:options){
            System.out.println(option);
        }
        System.out.println(options.size());

    }
}
