package Day12OfYoutubeExample;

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
        //finding the total number of rows in a table
        int rows=driver.findElements(By.xpath("//table[@name='BookTable']/tbody/tr")).size();

        //find the total number of rows in a all the table
        //int rows=driver.findElements(By.tagName("tr")).size();
        System.out.println(rows);

        //find the total number of columns
        int columns=driver.findElements(By.xpath("//table[@name='BookTable']/tbody/tr/th")).size();
        //total columns in all tables
        //int columns=driver.findElements(By.tagName("th")).size();
        System.out.println(columns);

        //Read data in a specific row
        String bookName=driver.findElement(By.xpath("//table[@name='BookTable']/tbody/tr[5]/td[1]")).getText();
        System.out.println(bookName);

        //read data from all rows and columns
        for(int r=2;r<=rows;r++){
            for(int c=1;c<=columns;c++){
                String value=driver.findElement(By.xpath("//table[@name='BookTable']//tr["+r+"]//td["+c+"]")).getText();
                System.out.print(value+" ");
            }
            System.out.println();
        }
        //print the bookname who's authorname is mukesh
        for(int i=2;i<=rows;i++){
            String authorName=driver.findElement(By.xpath("//table[@name='BookTable']/tbody/tr["+i+"]/td[2]")).getText();
            if(authorName.equals("Mukesh")){
                String bookNames=driver.findElement(By.xpath("//table[@name='BookTable']/tbody/tr["+i+"]/td[1]")).getText();
                System.out.println(bookNames);
            }
        }
        //find the total price of books
        int totalPrice=0;
        for(int i=2;i<=rows;i++){
            String price=driver.findElement(By.xpath("//table[@name='BookTable']//tr["+i+"]//td[4]")).getText();
           totalPrice+=Integer.parseInt(price);
        }
        System.out.println(totalPrice);
    }
}
