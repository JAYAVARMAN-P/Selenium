package RevisionSecondTime11;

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
        WebElement selectdrp=driver.findElement(By.xpath("//select[@id='country']"));
        Select select=new Select(selectdrp);
        List<WebElement> options=select.getOptions();
        for(WebElement option:options){
            System.out.println(option.getText());
        }
        select.selectByVisibleText("France");
       // select.selectByIndex(2);
        select.selectByValue("china");
        System.out.println(select.getFirstSelectedOption().getText());
        List<WebElement>all=select.getAllSelectedOptions();
        for(WebElement a:all){
            System.out.println(a.getText());
        }
    }
}
