package Day19OfYoutubeExample;

import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class ShadowDOMDemo {
    public static void main(String[]args) throws InterruptedException {
        WebDriver driver=new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://dev.automationtesting.in/shadow-dom");
        driver.manage().window().maximize();
        Thread.sleep(2000);
        //SearchContext shadow1=driver.findElement(By.cssSelector("#shadow-root")).getShadowRoot();
        //Thread.sleep(1000);
        /*String Dom=shadow1.findElement(By.cssSelector("#shadow-element")).getText();
        System.out.println("Dom "+Dom);
        SearchContext shadow2=shadow1.findElement(By.cssSelector("#inner-shadow-dom")).getShadowRoot();
        String nestedDom=shadow2.findElement(By.cssSelector("#nested-shadow-element")).getText();
        System.out.println("Nested Dom "+nestedDom);
        SearchContext shadow3=shadow2.findElement(By.cssSelector("#nested-shadow-dom")).getShadowRoot();
        String multiNestedDom=shadow3.findElement(By.cssSelector("#multi-nested-shadow-element")).getText();
        System.out.println("Multi-nested-dom "+multiNestedDom);*/


        SearchContext shadow1=driver.findElement(By.cssSelector("#shadow-root")).getShadowRoot();
        Thread.sleep(1000);
        String dom=shadow1.findElement(By.cssSelector("#shadow-element")).getText();
        System.out.println("Dom "+dom);
        SearchContext shadow2=shadow1
                .findElement(By.cssSelector("#inner-shadow-dom")).getShadowRoot()
                .findElement(By.cssSelector("#nested-shadow-dom")).getShadowRoot();
        Thread.sleep(1000);
        String multiNestedDom=shadow2.findElement(By.cssSelector("#multi-nested-shadow-element")).getText();
        System.out.println(multiNestedDom);

    }
}
