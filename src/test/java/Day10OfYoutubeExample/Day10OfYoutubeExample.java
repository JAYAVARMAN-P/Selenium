package Day10OfYoutubeExample;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class Day10OfYoutubeExample {
    public static void main(String[]args){
        WebDriver driver=new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://ui.vision/demo/webtest/frames/");
        driver.manage().window().maximize();

        //frame1
        WebElement frame1=driver.findElement(By.xpath("//frame[@src='frame_1.html']"));
        driver.switchTo().frame(frame1);//entered into the frame
        driver.findElement(By.xpath("//input[@name='mytext1']")).sendKeys("Jayavarman");
        driver.switchTo().defaultContent();//Exit from frame and moves to normal webpage

        //frame2
        WebElement frame2=driver.findElement(By.xpath("//frame[@src='frame_2.html']"));
        driver.switchTo().frame(frame2);
        driver.findElement(By.xpath("//input[@name='mytext2']")).sendKeys("Java");
        driver.switchTo().defaultContent();

        //frame3
        WebElement frame3=driver.findElement(By.xpath("//frame[@src='frame_3.html']"));
        driver.switchTo().frame(frame3);
        driver.findElement(By.xpath("//input[@name='mytext3']")).sendKeys("I am in frame3");
        //inner frame part of frame 3
        driver.switchTo().frame(0);
        driver.findElement(By.xpath(""));
        driver.switchTo().defaultContent();

    }
}
