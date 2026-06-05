package RevisionSecondTime13;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class DynamicWebTable {
    public static void main(String[]args){
        WebDriver driver=new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://testautomationpractice.blogspot.com/");
        driver.manage().window().maximize();
        int pages=driver.findElements(By.xpath("//ul[@id='pagination']//li")).size();
        System.out.println(pages);
        int rows=driver.findElements(By.xpath("//table[@id='productTable']//tbody/tr")).size();
        System.out.println(rows);
        int columns=driver.findElements(By.xpath("//table[@id='productTable']/thead/tr/th")).size();
        System.out.println(columns);
        for(int i=1;i<=pages;i++){
            if(i>1){
                driver.findElement(By.xpath("//ul[@id='pagination']//li/a[text()='"+i+"']")).click();
            }
            for(int j=1;j<=rows;j++){
                for(int k=1;k<=columns;k++){
                    String value=driver.findElement(By.xpath("//table[@id='productTable']//tbody/tr["+j+"]/td["+k+"]")).getText();
                    System.out.print(value+" ");
                }
                driver.findElement(By.xpath("//table[@id='productTable']//tbody/tr[" + j + "]/td[4]/input[@type='checkbox']")).click();
                System.out.println();
            }
        }

    }
}
