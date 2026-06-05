package Day8OfYoutubeExample;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.net.MalformedURLException;
import java.time.Duration;
import java.util.Set;

public class Day8OfYoutubeExample {
    public static void main(String[]args) throws MalformedURLException {
        WebDriver driver=new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        //driver.navigate().to("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        //URL myurl=new URL("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        //driver.navigate().to(myurl);
        driver.manage().window().maximize();
        //driver.navigate().refresh();

       driver.navigate().to("https://demo.nopcommerce.com/");


        driver.navigate().back();
        driver.navigate().forward();
        //driver.navigate().to("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

        //driver.findElement(By.xpath("//a[contains(text(),'OrangeHRM, Inc')]")).click();
        //System.out.println(driver.getTitle()+" "+driver.getCurrentUrl());

        //driver.navigate().forward();
        //System.out.println(driver.getTitle()+" "+driver.getCurrentUrl());

        Set<String> windowIds=driver.getWindowHandles();

        //Appraoch1
        /*List<String> windows =new ArrayList<>(windowIds);
        String parentId=windows.get(0);
        String childId=windows.get(1);
        driver.switchTo().window(childId);
        System.out.println(driver.getTitle());

        driver.switchTo().window(parentId);
        System.out.println(driver.getTitle());*/

        //Apprach2
        /*for(String window:windowIds){
            String title=driver.switchTo().window(window).getTitle();
            System.out.println(title);
            if(title.equals("OrangeHRM")){
               driver.close();
            }*/
        }
    }

