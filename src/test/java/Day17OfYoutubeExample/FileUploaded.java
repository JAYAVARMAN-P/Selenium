package Day17OfYoutubeExample;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class FileUploaded {
    public static void main(String[] args) {
        WebDriver driver=new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://testautomationpractice.blogspot.com/");
        driver.manage().window().maximize();

        //single File
        //driver.findElement(By.xpath("//input[@id='singleFileInput']")).sendKeys("C:\\Users\\2479306\\Desktop\\students.txt");

        //multiple file
        String file1="C:\\Users\\2479306\\Downloads\\ParkSmart_TestCases_RTM_v2_1.docx";
        String file2="C:\\Users\\2479306\\Downloads\\POD – 71.docx";
        driver.findElement(By.xpath("//input[@id='multipleFilesInput']")).sendKeys(file1+"\n"+file2);
        driver.findElement(By.xpath("//button[contains(text(),'Upload Multiple Files')]")).click();
    }
}
