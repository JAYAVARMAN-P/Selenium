package RevisionSecondTime12;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class StaticTable {
    public static void main(String[]args){
        WebDriver driver=new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://testautomationpractice.blogspot.com/");
        driver.manage().window().maximize();
        int rows=driver.findElements(By.xpath("//table[@name='BookTable']/tbody/tr")).size();
        int columns=driver.findElements(By.xpath("//table[@name='BookTable']/tbody/tr/th")).size();
        String author=driver.findElement(By.xpath("//table[@name='BookTable']/tbody/tr[6]/td[2]")).getText();
        System.out.println(author);
        for(int i=2;i<=rows;i++){
            for(int j=1;j<columns;j++){
                String value=driver.findElement(By.xpath("//table[@name='BookTable']/tbody/tr["+i+"]/td["+j+"]")).getText();
                System.out.println(value);
            }
            System.out.println();
        }
        for(int i=2;i<=rows;i++){
            String authorName=driver.findElement(By.xpath("//table[@name='BookTable']/tbody/tr["+i+"]/td[2]")).getText();
            if(authorName.equals("Mukesh")){
                String bookName=driver.findElement(By.xpath("//table[@name='BookTable']/tbody/tr["+i+"]/td[1]")).getText();
                System.out.println(bookName);
            }
        }
        int totalPrice=0;
        for(int i=2;i<=rows;i++){
            String value=driver.findElement(By.xpath("//table[@name='BookTable']/tbody/tr["+i+"]/td[4]")).getText();
            totalPrice+=Integer.parseInt(value);
        }
        System.out.println(totalPrice);
    }
}
