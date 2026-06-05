package RevisionSecondTime19;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.v145.page.model.WebAppManifest;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.List;

public class BrokenLinksDemo {
    public static void main(String[] args) throws IOException {
        WebDriver driver=new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("http://www.deadlinkcity.com/");
        driver.manage().window().maximize();
        List<WebElement> brokenLinks=driver.findElements(By.tagName("a"));
        int totalNumberOfBrokenLinks=0;
        for(WebElement broken:brokenLinks){
            String hrefValue=broken.getAttribute("href");
            if(hrefValue==null || hrefValue.isEmpty()){
                continue;
            }
            try{
                URL myurl=new URL(hrefValue);
                HttpURLConnection connection=(HttpURLConnection) myurl.openConnection();
                connection.connect();
                if(connection.getResponseCode()>=400){
                    totalNumberOfBrokenLinks++;
                    System.out.println("Broken links");
                }else{
                    System.out.println("Not a broken links");
                }
            }catch(Exception e){

            }
        }
        System.out.println(totalNumberOfBrokenLinks);
    }
}
