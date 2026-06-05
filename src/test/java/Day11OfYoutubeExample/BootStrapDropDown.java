package Day11OfYoutubeExample;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.time.Duration;
import java.util.List;

public class BootStrapDropDown {
    public static void main(String[]args){
        WebDriver driver=new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://phppot.com/demo/jquery-dependent-dropdown-list-countries-and-states/");
        driver.manage().window().maximize();
        WebElement country=driver.findElement(By.xpath("//select[@id='country-list']"));
        Select select=new Select(country);
        select.selectByVisibleText("USA");
        List<WebElement> options=select.getOptions();
        System.out.println(options.size());
        for(WebElement option:options){
            System.out.println(option.getText());
        }

    }
}
