package RevisionDay13;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class DynamicTable {
    public static void main(String[] args) {
        WebDriver driver=new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://testautomationpractice.blogspot.com/");
        driver.manage().window().maximize();
        int totalpages=driver.findElements(By.xpath("//ul[@id='pagination']//li")).size();
        System.out.println(totalpages);
        int rows=driver.findElements(By.xpath("//table[@id='productTable']//tbody//tr")).size();
        System.out.println(rows);
        int columns=driver.findElements(By.xpath("//table[@id='productTable']//thead/tr/th")).size();
        System.out.println(columns);
        for(int i=1;i<=totalpages;i++){
            if(i>1){
                driver.findElement(By.xpath("//ul[@id='pagination']//a[text()='"+i+"']")).click();
            }
            for(int r=2;r<=rows;r++){
                for(int c=1;c<=columns;c++){
                    String value=driver.findElement(By.xpath("//table[@id='productTable']//tbody/tr["+r+"]/td["+c+"]")).getText();
                    System.out.print(value+" ");
                }
                System.out.println();
            }
        }
    }
}
