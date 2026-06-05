package RevisionDay12;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class StaticWebTable {
    public static void main(String[]args){
        WebDriver driver=new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://testautomationpractice.blogspot.com/");
        driver.manage().window().maximize();
        int rows=driver.findElements(By.xpath("//table[@name='BookTable']/tbody/tr")).size();
        int columns=driver.findElements(By.xpath("//table[@name='BookTable']/tbody/tr/th")).size();
        for(int r=2;r<=rows;r++){
            for(int c=1;c<=columns;c++){
                String value=driver.findElement(By.xpath("//table[@name='BookTable']//tr["+r+"]//td["+c+"]")).getText();
                System.out.print(value+" ");
            }
            System.out.println();
        }
        for(int r=2;r<=rows;r++){
            String author=driver.findElement(By.xpath("//table[@name='BookTable']//tr["+r+"]//td[2]")).getText();
            if(author.equals("Mukesh")){
                String bookname=driver.findElement(By.xpath("//table[@name='BookTable']//tr["+r+"]//td[1]")).getText();
                System.out.println(bookname+" ");
            }
        }
        int totalprice=0;
        for(int r=2;r<=rows;r++){
            String price=driver.findElement(By.xpath("//table[@name='BookTable']//tr["+r+"]//td[4]")).getText();
            int pr=Integer.parseInt(price);
            totalprice+=pr;
            System.out.println(pr+" ");
        }
        System.out.println(totalprice);
    }
}
