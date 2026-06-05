package RevisionDay19;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.List;

public class BrokenLinks {
    public static void main(String[] args) throws IOException {
        WebDriver driver=new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("http://www.deadlinkcity.com/");
        driver.manage().window().maximize();
        List<WebElement> brokenLinks=driver.findElements(By.tagName("a"));
        int numberOfBrokenLinks=0;
        for(WebElement link:brokenLinks){
            String href=link.getAttribute("href");
            if(href==null || href.isEmpty()){
                System.out.println("link is empty or null ");
                continue;
            }
            try{
                URL myURL=new URL(href);
                HttpURLConnection connection=(HttpURLConnection) myURL.openConnection();
                connection.connect();
                if(connection.getResponseCode()>=400){
                    System.out.println("Broken link");
                    numberOfBrokenLinks++;
                }else{
                    System.out.println("Not a broken link");
                }
            }catch (Exception e){

            }
        }
        System.out.println(brokenLinks.size());
        System.out.println(numberOfBrokenLinks);
    }
}
