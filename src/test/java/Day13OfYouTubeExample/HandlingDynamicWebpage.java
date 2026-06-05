package Day13OfYouTubeExample;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.List;

public class HandlingDynamicWebpage {
    public static void main(String[]args){
        WebDriver driver=new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://testautomationpractice.blogspot.com/");
        driver.manage().window().maximize();
        int rows=driver.findElements(By.xpath("//table[@id='productTable']/tbody/tr")).size();
        int columns=driver.findElements(By.xpath("//table[@id='productTable']/thead/tr/th")).size();
        System.out.println(rows+" "+columns);
        List<WebElement> size=driver.findElements(By.xpath("//ul[@id='pagination']/li"));
        int totalpages=size.size();
        System.out.println(totalpages);
        for(int page=1;page<=totalpages;page++) {
            if(page>1){
                driver.findElement(By.xpath("//ul[@id='pagination']//a[text()='" + page + "']")).click();
            }
            for (int i = 1; i <= rows; i++) {
                for (int j = 1; j <= columns; j++) {
                    String value = driver.findElement(By.xpath("//table[@id='productTable']/tbody/tr[" + i + "]/td[" + j + "]")).getText();
                    System.out.print(value + " ");
                }
                driver.findElement(By.xpath("//table[@id='productTable']/tbody/tr[" + i + "]/td[4]/input[@type='checkbox']")).click();
                System.out.println();
            }
        }
    }
}
