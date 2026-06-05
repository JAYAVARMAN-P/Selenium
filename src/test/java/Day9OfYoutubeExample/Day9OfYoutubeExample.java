package Day9OfYoutubeExample;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.List;

public class Day9OfYoutubeExample {
    public static void main(String[] args){
        WebDriver driver=new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://testautomationpractice.blogspot.com/");
        driver.manage().window().maximize();
        //1)Selecting a specific checkboxes
        //driver.findElement(By.id("sunday")).click();

        //2)Selecting all checkboxes
        List<WebElement> checkboxes=driver.findElements(By.xpath("//input[@class='form-check-input' and @type='checkbox']"));
        /*for(WebElement checkbox:checkboxes){
            checkbox.click();
        }*/
        /*for(int i=0;i<checkboxes.size();i++){
            checkboxes.get(i).click();
        }*/

        //3)Select last 3 checkboxes
        /*for(int i=checkboxes.size()-3;i< checkboxes.size();i++){
            checkboxes.get(i).click();
        }*/

        //4)Selecting first 3 checkboxes
        for(int i=0;i< checkboxes.size()-4;i++){
            checkboxes.get(i).click();
        }

        //5)Unselect the checkboxes if selected
        for(int i=0;i< checkboxes.size();i++){
            if(checkboxes.get(i).isSelected()){
                checkboxes.get(i).click();
            }
        }
    }
}
