package Day19OfYoutubeExample;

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

public class BrokenLinkDemo {
    public static void main(String[]args) throws IOException {
        WebDriver driver=new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("http://www.deadlinkcity.com/");
        driver.manage().window().maximize();
        List<WebElement> brokenLinks=driver.findElements(By.tagName("a"));
        int NumberOfBrokenLink=0;
        System.out.println("Total number of links "+brokenLinks.size());
        for(WebElement link:brokenLinks){
            String hrefValue=link.getAttribute("href");
            if(hrefValue==null||hrefValue.isEmpty()){
                System.out.println("It's either null or empty. So, it's not possible");
                continue;
            }
            //hit the URL
            try{
                URL linkURL=new URL(hrefValue);//convert the string to url
                HttpURLConnection connection= (HttpURLConnection) linkURL.openConnection();//open connection to the server
                connection.connect();//connect to the server
                if(connection.getResponseCode()>=400){
                    System.out.println("Broken link");
                    NumberOfBrokenLink++;
                }else{
                    System.out.println("Not a broken link");
                }
            }catch (Exception ignored){

            }

        }
        System.out.println(NumberOfBrokenLink);
    }
}
