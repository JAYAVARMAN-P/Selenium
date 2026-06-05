package Day11OfYoutubeExample;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.time.Duration;
import java.util.List;

public class SelectDropDown {
    public static void main(String[]args){
        WebDriver driver=new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://testautomationpractice.blogspot.com/");
        driver.manage().window().maximize();
        WebElement dropCountry= driver.findElement(By.xpath("//select[@id='country']"));
        Select select=new Select(dropCountry);
        //select.selectByVisibleText("Japan");
        //select.selectByValue("uk");
        select.selectByIndex(7);
        List<WebElement> options=select.getOptions();
        for(WebElement option:options){
            System.out.println(option.getText());
        }
        System.out.println(options.size());
    }
}
